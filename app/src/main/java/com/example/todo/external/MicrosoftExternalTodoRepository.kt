package com.example.todo.external

import android.app.Activity
import android.content.Context
import com.example.todo.R
import com.microsoft.identity.client.AcquireTokenSilentParameters
import com.microsoft.identity.client.AuthenticationCallback
import com.microsoft.identity.client.IAccount
import com.microsoft.identity.client.IAuthenticationResult
import com.microsoft.identity.client.IPublicClientApplication
import com.microsoft.identity.client.ISingleAccountPublicClientApplication
import com.microsoft.identity.client.PublicClientApplication
import com.microsoft.identity.client.SilentAuthenticationCallback
import com.microsoft.identity.client.SignInParameters
import com.microsoft.identity.client.exception.MsalException
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

@Singleton
class MicrosoftExternalTodoRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val graphClient: MicrosoftGraphClient
) : ExternalTodoRepository {
    private val _state = MutableStateFlow(ExternalTodoState())
    override val state: StateFlow<ExternalTodoState> = _state.asStateFlow()

    private var publicClientApplication: ISingleAccountPublicClientApplication? = null
    private var account: IAccount? = null

    override suspend fun connectMicrosoft(activity: Activity) {
        setMicrosoftProvider(
            isEnabled = false,
            status = ExternalTodoProviderStatus.CONNECTING
        )
        runCatching {
            val app = getPublicClientApplication()
            val result = signIn(app, activity)
            account = result.account
            setMicrosoftProvider(isEnabled = true, status = ExternalTodoProviderStatus.READY)
            loadTasks(result.accessToken)
        }.onFailure { throwable ->
            _state.update {
                it.copy(
                    isLoading = false,
                    error = ExternalTodoError(throwable.message ?: "Microsoft To Do 연결에 실패했습니다.")
                )
            }
            setMicrosoftProvider(isEnabled = false, status = ExternalTodoProviderStatus.ERROR)
        }
    }

    override suspend fun disconnectMicrosoft() {
        val app = getPublicClientApplication()
        runCatching { signOut(app) }
        account = null
        _state.update { it.copy(tasks = emptyList(), isLoading = false, error = null) }
        setMicrosoftProvider(isEnabled = false, status = ExternalTodoProviderStatus.READY)
    }

    override suspend fun refreshMicrosoftTasks() {
        if (!_state.value.isMicrosoftConnected) return
        runCatching {
            val app = getPublicClientApplication()
            val currentAccount = account ?: getCurrentAccount(app).also { account = it }
            val token = acquireTokenSilent(app, currentAccount)
            loadTasks(token)
        }.onFailure { throwable ->
            _state.update {
                it.copy(
                    isLoading = false,
                    error = ExternalTodoError(throwable.message ?: "Microsoft To Do를 새로고침하지 못했습니다.")
                )
            }
        }
    }

    private suspend fun loadTasks(accessToken: String) {
        _state.update { it.copy(isLoading = true, error = null) }
        val lists = graphClient.getTodoLists(accessToken)
        val tasks = lists.flatMap { graphClient.getTasks(accessToken, it) }
        _state.update { it.copy(tasks = tasks, isLoading = false, error = null) }
    }

    private suspend fun getPublicClientApplication(): ISingleAccountPublicClientApplication {
        publicClientApplication?.let { return it }
        return suspendCancellableCoroutine { continuation ->
            PublicClientApplication.createSingleAccountPublicClientApplication(
                context,
                R.raw.auth_config_single_account,
                object : IPublicClientApplication.ISingleAccountApplicationCreatedListener {
                    override fun onCreated(application: ISingleAccountPublicClientApplication) {
                        publicClientApplication = application
                        continuation.resume(application)
                    }

                    override fun onError(exception: MsalException) {
                        continuation.resumeWithException(exception)
                    }
                }
            )
        }
    }

    private suspend fun signIn(
        application: ISingleAccountPublicClientApplication,
        activity: Activity
    ): IAuthenticationResult = suspendCancellableCoroutine { continuation ->
        val parameters = SignInParameters.builder()
            .withActivity(activity)
            .withScopes(MICROSOFT_GRAPH_SCOPES.toList())
            .withCallback(
                object : AuthenticationCallback {
                    override fun onSuccess(authenticationResult: IAuthenticationResult) {
                        continuation.resume(authenticationResult)
                    }

                    override fun onError(exception: MsalException) {
                        continuation.resumeWithException(exception)
                    }

                    override fun onCancel() {
                        continuation.resumeWithException(IllegalStateException("Microsoft 로그인이 취소되었습니다."))
                    }
                }
            )
            .build()
        application.signIn(parameters)
    }

    private suspend fun signOut(
        application: ISingleAccountPublicClientApplication
    ): Boolean = suspendCancellableCoroutine { continuation ->
        application.signOut(object : ISingleAccountPublicClientApplication.SignOutCallback {
            override fun onSignOut() {
                continuation.resume(true)
            }

            override fun onError(exception: MsalException) {
                continuation.resumeWithException(exception)
            }
        })
    }

    private suspend fun getCurrentAccount(
        application: ISingleAccountPublicClientApplication
    ): IAccount = suspendCancellableCoroutine { continuation ->
        application.getCurrentAccountAsync(
            object : ISingleAccountPublicClientApplication.CurrentAccountCallback {
                override fun onAccountLoaded(activeAccount: IAccount?) {
                    if (activeAccount == null) {
                        continuation.resumeWithException(IllegalStateException("Microsoft 계정 연결이 필요합니다."))
                    } else {
                        continuation.resume(activeAccount)
                    }
                }

                override fun onAccountChanged(priorAccount: IAccount?, currentAccount: IAccount?) = Unit

                override fun onError(exception: MsalException) {
                    continuation.resumeWithException(exception)
                }
            }
        )
    }

    private suspend fun acquireTokenSilent(
        application: ISingleAccountPublicClientApplication,
        currentAccount: IAccount
    ): String = suspendCancellableCoroutine { continuation ->
        val parameters = AcquireTokenSilentParameters.Builder()
            .forAccount(currentAccount)
            .fromAuthority(currentAccount.authority)
            .withScopes(MICROSOFT_GRAPH_SCOPES.toList())
            .withCallback(object : SilentAuthenticationCallback {
                override fun onSuccess(authenticationResult: IAuthenticationResult) {
                    continuation.resume(authenticationResult.accessToken)
                }

                override fun onError(exception: MsalException) {
                    continuation.resumeWithException(exception)
                }
            })
            .build()
        application.acquireTokenSilentAsync(parameters)
    }

    private fun setMicrosoftProvider(isEnabled: Boolean, status: ExternalTodoProviderStatus) {
        _state.update { state ->
            state.copy(
                providers = state.providers.map { providerState ->
                    if (providerState.provider == ExternalTodoProvider.MICROSOFT_TODO) {
                        providerState.copy(isEnabled = isEnabled, status = status)
                    } else {
                        providerState
                    }
                }
            )
        }
    }

    private companion object {
        val MICROSOFT_GRAPH_SCOPES = arrayOf("Tasks.Read")
    }
}
