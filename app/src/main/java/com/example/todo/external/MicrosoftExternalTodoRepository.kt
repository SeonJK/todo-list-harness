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
import com.microsoft.identity.client.exception.MsalUiRequiredException
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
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
    private val repositoryScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    init {
        repositoryScope.launch {
            restoreMicrosoftConnection()
        }
    }

    override suspend fun connectMicrosoft(activity: Activity) {
        setMicrosoftProvider(
            isEnabled = false,
            status = ExternalTodoProviderStatus.CONNECTING
        )
        runCatching {
            val app = getPublicClientApplication()
            val currentAccount = account ?: getCurrentAccountOrNull(app)
            val accessToken = if (currentAccount == null) {
                val result = signIn(app, activity)
                account = result.account
                result.accessToken
            } else {
                account = currentAccount
                acquireTokenForCurrentAccount(app, activity, currentAccount)
            }
            setMicrosoftProvider(isEnabled = true, status = ExternalTodoProviderStatus.READY)
            loadTasks(accessToken)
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
            val currentAccount = account ?: getCurrentAccountOrNull(app)
                ?.also { account = it }
                ?: error("Microsoft 계정 연결이 필요합니다.")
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

    private suspend fun restoreMicrosoftConnection() {
        runCatching {
            val app = getPublicClientApplication()
            val currentAccount = getCurrentAccountOrNull(app)
            account = currentAccount
            if (currentAccount != null) {
                setMicrosoftProvider(isEnabled = true, status = ExternalTodoProviderStatus.READY)
            }
        }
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

    private suspend fun signInAgain(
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
        application.signInAgain(parameters)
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

    private suspend fun getCurrentAccountOrNull(
        application: ISingleAccountPublicClientApplication
    ): IAccount? = suspendCancellableCoroutine { continuation ->
        application.getCurrentAccountAsync(
            object : ISingleAccountPublicClientApplication.CurrentAccountCallback {
                override fun onAccountLoaded(activeAccount: IAccount?) {
                    continuation.resume(activeAccount)
                }

                override fun onAccountChanged(priorAccount: IAccount?, currentAccount: IAccount?) = Unit

                override fun onError(exception: MsalException) {
                    continuation.resumeWithException(exception)
                }
            }
        )
    }

    private suspend fun acquireTokenForCurrentAccount(
        application: ISingleAccountPublicClientApplication,
        activity: Activity,
        currentAccount: IAccount
    ): String {
        return try {
            acquireTokenSilent(application, currentAccount)
        } catch (exception: MsalUiRequiredException) {
            val result = signInAgain(application, activity)
            account = result.account
            result.accessToken
        }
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
