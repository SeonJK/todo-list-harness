#!/usr/bin/env bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
APPS_DIR="$ROOT_DIR/apps"

required_docs=(
  "AGENTS.md"
  "ARCHITECTURE.md"
  "PLANS.md"
  "DESIGN.md"
  "FRONTEND.md"
  "QUALITY_SCORE.md"
  "RELIABILITY.md"
  "SECURITY.md"
  "index.md"
)

failures=0

note() {
  printf '%s\n' "$1"
}

error() {
  printf 'ERROR: %s\n' "$1"
  failures=$((failures + 1))
}

require_pattern() {
  local file="$1"
  local app_name="$2"
  local label="$3"
  local pattern="$4"

  if ! grep -Eq "$pattern" "$file"; then
    error "$app_name $(basename "$file") missing required section: $label"
  fi
}

check_required_docs() {
  local app_dir="$1"
  local app_name="$2"
  local doc

  for doc in "${required_docs[@]}"; do
    if [[ ! -f "$app_dir/$doc" ]]; then
      error "$app_name missing required document: $doc"
    fi
  done
}

check_document_minimums() {
  local app_dir="$1"
  local app_name="$2"

  local agents_file="$app_dir/AGENTS.md"
  local architecture_file="$app_dir/ARCHITECTURE.md"
  local plans_file="$app_dir/PLANS.md"
  local design_file="$app_dir/DESIGN.md"
  local frontend_file="$app_dir/FRONTEND.md"
  local quality_file="$app_dir/QUALITY_SCORE.md"
  local reliability_file="$app_dir/RELIABILITY.md"
  local security_file="$app_dir/SECURITY.md"
  local index_file="$app_dir/index.md"

  [[ -f "$agents_file" ]] && {
    require_pattern "$agents_file" "$app_name" "작업 시작 전 필독 순서" '^##[[:space:]]+작업 시작 전 필독 순서'
    require_pattern "$agents_file" "$app_name" "프로젝트 개요" '^##[[:space:]]+프로젝트 개요'
    require_pattern "$agents_file" "$app_name" "문서 구조" '^##[[:space:]]+문서 구조'
    require_pattern "$agents_file" "$app_name" "작업 원칙" '^##[[:space:]]+작업 원칙'
    require_pattern "$agents_file" "$app_name" "금지 사항" '^##[[:space:]]+금지 사항'
  }

  [[ -f "$architecture_file" ]] && {
    require_pattern "$architecture_file" "$app_name" "기술 스택" '^##[[:space:]]+기술 스택'
    require_pattern "$architecture_file" "$app_name" "레이어 구조" '^##[[:space:]]+레이어 구조'
    require_pattern "$architecture_file" "$app_name" "의존성 규칙" '^##[[:space:]]+.*의존성.*규칙'
  }

  [[ -f "$plans_file" ]] && {
    require_pattern "$plans_file" "$app_name" "개발 원칙" '^##[[:space:]]+개발 원칙'
    require_pattern "$plans_file" "$app_name" "목표" '목표:'
    require_pattern "$plans_file" "$app_name" "완료 기준" '완료 기준:'
  }

  [[ -f "$design_file" ]] && {
    require_pattern "$design_file" "$app_name" "디자인 원칙" '^##[[:space:]]+디자인 원칙'
    require_pattern "$design_file" "$app_name" "디자인 시스템" '^##[[:space:]]+디자인 시스템'
    require_pattern "$design_file" "$app_name" "언어" '^##[[:space:]]+언어'
    require_pattern "$design_file" "$app_name" "화면 구성" '^##[[:space:]]+화면 구성'
  }

  [[ -f "$frontend_file" ]] && {
    require_pattern "$frontend_file" "$app_name" "기본 원칙" '^##[[:space:]]+기본 원칙'
    require_pattern "$frontend_file" "$app_name" "파일 구조 규칙" '^##[[:space:]]+파일 구조 규칙'
    require_pattern "$frontend_file" "$app_name" "상태 관리 규칙" '^##[[:space:]]+상태 관리 규칙'
    require_pattern "$frontend_file" "$app_name" "금지 사항" '^##[[:space:]]+금지 사항'
  }

  [[ -f "$quality_file" ]] && {
    require_pattern "$quality_file" "$app_name" "코드 품질 기준" '^##[[:space:]]+코드 품질 기준'
    require_pattern "$quality_file" "$app_name" "필수 규칙" '^###?[[:space:]]+필수 규칙'
    require_pattern "$quality_file" "$app_name" "네이밍" '^###?[[:space:]]+네이밍'
    require_pattern "$quality_file" "$app_name" "레이어 규칙" '^###?[[:space:]]+레이어.*규칙'
  }

  [[ -f "$reliability_file" ]] && {
    require_pattern "$reliability_file" "$app_name" "안정성 기준" '^##[[:space:]]+안정성 기준'
    require_pattern "$reliability_file" "$app_name" "상태 복원" '^###?[[:space:]]+상태 복원'
    if ! grep -Eq '^###?[[:space:]]+(크래시 방지|런타임 안정성|알림 안정성|데이터 안정성)' "$reliability_file"; then
      error "$app_name RELIABILITY.md missing required section: 크래시 또는 런타임 안정성"
    fi
  }

  [[ -f "$security_file" ]] && {
    require_pattern "$security_file" "$app_name" "보안 기준" '^##[[:space:]]+보안 기준'
    require_pattern "$security_file" "$app_name" "권한 최소화" '^###?[[:space:]]+권한 최소화'
    require_pattern "$security_file" "$app_name" "입력 처리" '^###?[[:space:]]+입력 처리'
    require_pattern "$security_file" "$app_name" "외부 통신" '^###?[[:space:]]+외부 통신'
  }

  [[ -f "$index_file" ]] && {
    require_pattern "$index_file" "$app_name" "기능 목록" '^##[[:space:]]+기능 목록'
  }
}

check_feature_specs() {
  local app_dir="$1"
  local app_name="$2"
  local index_file="$app_dir/index.md"
  local spec_refs=()

  if [[ ! -f "$index_file" ]]; then
    return
  fi

  while IFS= read -r line; do
    spec_refs+=("$line")
  done < <(grep -oE '[[:alnum:]_-]+\.md' "$index_file" | sort -u || true)

  if [[ "${#spec_refs[@]}" -eq 0 ]]; then
    error "$app_name index.md does not list any feature spec files"
    return
  fi

  local spec_count=0
  local spec_ref
  for spec_ref in "${spec_refs[@]}"; do
    if [[ "$spec_ref" == "index.md" ]]; then
      continue
    fi
    spec_count=$((spec_count + 1))
    if [[ ! -f "$app_dir/$spec_ref" ]]; then
      error "$app_name index.md references missing spec: $spec_ref"
      continue
    fi
    check_spec_minimums "$app_dir/$spec_ref" "$app_name"
  done

  if [[ "$spec_count" -eq 0 ]]; then
    error "$app_name index.md does not reference any feature spec besides itself"
  fi
}

check_spec_minimums() {
  local spec_file="$1"
  local app_name="$2"

  require_pattern "$spec_file" "$app_name" "개요" '^##[[:space:]]+개요'

  if ! grep -Eq '^##[[:space:]]+(기능 상세|사용자 시나리오|우선순위|마감일|방식 1|상세|동작)' "$spec_file"; then
    error "$app_name $(basename "$spec_file") missing required section: 하나 이상의 상세 섹션"
  fi
}

check_plan_phases() {
  local app_dir="$1"
  local app_name="$2"
  local plan_file="$app_dir/PLANS.md"
  local phases=()

  if [[ ! -f "$plan_file" ]]; then
    return
  fi

  while IFS= read -r line; do
    phases+=("$line")
  done < <(grep -oE 'Phase[[:space:]]+[0-9]+' "$plan_file" | awk '{print $2}')

  if [[ "${#phases[@]}" -eq 0 ]]; then
    error "$app_name PLANS.md has no phase declarations"
    return
  fi

  local expected=1
  local phase
  for phase in "${phases[@]}"; do
    if [[ "$phase" -ne "$expected" ]]; then
      error "$app_name PLANS.md phase order is invalid: expected Phase $expected but found Phase $phase"
      break
    fi
    expected=$((expected + 1))
  done

  if ! grep -q '완료 기준' "$plan_file"; then
    error "$app_name PLANS.md is missing completion criteria"
  fi
}

check_agents_paths() {
  local app_dir="$1"
  local app_name="$2"
  local agents_file="$app_dir/AGENTS.md"

  if [[ ! -f "$agents_file" ]]; then
    return
  fi

  if grep -Eq 'docs/product-specs|docs/DESIGN\.md|docs/exec-plans|todo-app-docs|archive/' "$agents_file"; then
    error "$app_name AGENTS.md contains outdated document path references"
  fi
}

check_duplicate_doc_sets() {
  local app_dir="$1"
  local app_name="$2"
  local duplicates

  duplicates="$(find "$app_dir" -mindepth 2 -type f \( -name 'AGENTS.md' -o -name 'ARCHITECTURE.md' -o -name 'PLANS.md' -o -name 'DESIGN.md' -o -name 'FRONTEND.md' -o -name 'QUALITY_SCORE.md' -o -name 'RELIABILITY.md' -o -name 'SECURITY.md' -o -name 'index.md' \) -print)"
  if [[ -n "$duplicates" ]]; then
    error "$app_name contains nested duplicate harness docs"
  fi
}

main() {
  if [[ ! -d "$APPS_DIR" ]]; then
    error "apps directory not found: $APPS_DIR"
  fi

  local app_dir
  for app_dir in "$APPS_DIR"/*; do
    [[ -d "$app_dir" ]] || continue
    local app_name
    app_name="$(basename "$app_dir")"
    note "Checking $app_name"
    check_required_docs "$app_dir" "$app_name"
    check_document_minimums "$app_dir" "$app_name"
    check_feature_specs "$app_dir" "$app_name"
    check_plan_phases "$app_dir" "$app_name"
    check_agents_paths "$app_dir" "$app_name"
    check_duplicate_doc_sets "$app_dir" "$app_name"
  done

  if [[ "$failures" -gt 0 ]]; then
    note ""
    note "Harness check failed with $failures issue(s)."
    exit 1
  fi

  note ""
  note "Harness check passed."
}

main "$@"
