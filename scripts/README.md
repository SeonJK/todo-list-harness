# Scripts

## `check-harness.sh`
repository harness 규칙을 검사하는 check 스크립트다.

현재 검사 항목:
- 각 app의 필수 문서 존재 여부
- `index.md`에 적힌 feature spec 파일 존재 여부
- `PLANS.md`의 phase 선언과 완료 기준 존재 여부
- `AGENTS.md`의 구 경로 참조 여부
- app 내부 nested duplicate harness 문서 존재 여부
- 각 문서의 최소 섹션 존재 여부

실행:

```bash
./scripts/check-harness.sh
```
