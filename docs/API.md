# PORT JIRA 기능명세서
아래는 명세서에 맞춘 **RESTful API 목록(초안)**입니다.
리소스 경로, 메서드, 권한, 주요 쿼리 파라미터/바디 필드 중심으로 정리했습니다. (모든 API는 Authorization: Bearer <JWT> 필요, 로그인/토큰 재발급 제외)

---

## 공통 규약(요약)
- 인증: Authorization: Bearer <access-token>
- 오류: 401(미인증), 403(권한없음), 404(없음), 409(중복/워크플로 제약), 422(검증 실패)
- 날짜/시간: ISO-8601 (서버 UTC 저장 권장)
- 페이징: cursor 기반 권장(정렬 키: createdAt, id / 알림은 notifiedAt, id)
- 감사/이벤트: 이슈 생성/수정/전환/코멘트에 대해 서버에서 issue_events 생성 → 알림 파이프라인 트리거

## 인증/Auth
- POST /auth/login — 이메일로 로그인 → {accessToken, refreshToken?} 발급
    - body: { email }
- POST /auth/token/refresh — (옵션) 리프레시 토큰으로 액세스 토큰 재발급
    - body: { refreshToken }
- POST /auth/logout — (옵션) 서버 저장 RT 무효화

## 사용자/Users
- POST /users — 사용자 등록 (비밀번호 없음)
    - body: { email, name, nickname } (중복 불가)
    - 생성 시 기본 ROLE_USER 부여
- GET /users/me — 내 정보 조회
- PATCH /users/me — 내 정보 수정
    - body: { name?, nickname? } (이메일 수정 불가)
- GET /users/{userId} — 사용자 단건 조회 (권한자 또는 본인)
- GET /users — 사용자 목록(관리용, 선택) ?q=...&page=&size=

## 권한/Roles (옵션: 관리용)
- GET /users/{userId}/roles
- PUT /users/{userId}/roles — 전체 치환(예: ["ROLE_USER","ROLE_ADMIN"])

## 프로젝트/Projects
- POST /projects — 생성 (요구: ROLE_ADMIN)
    - body: { key, name, description } (key: 대문자 3자리)
    - 생성자=OWNER 멤버 자동 등록
- GET /projects — 전체 조회 (모두 접근 가능)
- GET /projects/{projectId} — 단건 조회
- PATCH /projects/{projectId} — 수정 (요구: ROLE_ADMIN 또는 OWNER 정책에 맞게)
- DELETE /projects/{projectId} — 삭제 (요구: ROLE_ADMIN)

## 프로젝트 멤버/Project Members
- GET /projects/{projectId}/members — 목록 조회 (ROLE_USER 가능)
- PUT /projects/{projectId}/members/{userId} — 추가/수정 (OWNER)
    - body: { role: "OWNER"|"MEMBER"|"VIEWER" }
- DELETE /projects/{projectId}/members/{userId} — 제거 (OWNER)

## 워크플로우/Workflows (프로젝트별)
- POST /projects/{projectId}/workflows — 생성 (OWNER)
    - body: { name, statuses:[{code,name,sortOrder}], transitions:[{from,to,guard?}] }
- GET /projects/{projectId}/workflows — 목록
- GET /projects/{projectId}/workflows/{workflowId} — 상세
- PATCH /projects/{projectId}/workflows/{workflowId} — 수정 (OWNER, “사용 중이면 이슈 없음” 조건)
- DELETE /projects/{projectId}/workflows/{workflowId} — 삭제 (OWNER, 이슈 없을 때)
- PUT /projects/{projectId}/workflows/current — 현재 워크플로우 지정 (OWNER)
    - body: { workflowId }

## 이슈/Issues
- POST /projects/{projectId}/issues — 생성 (MEMBER/OWNER)
    - body: { title, description, priority?, assigneeId?, statusCode?, startDate?, endDate?, dueDate? }
    - 자동: reporter=me, issueKey=PROJECT-SEQ
- GET /projects/{projectId}/issues — 목록 (VIEWER 포함)
    - 필터:
    - status=, priority=, assigneeId=, dueDateFrom/To=, startDateFrom/To=
    - q=(제목/내용 검색),
    - 정렬: sort=createdAt|priority|title|reporter|issueKey|dueDate|startDate|endDate,(asc|desc)
    - 페이지: page,size 또는 키셋 cursor,limit
- GET /projects/{projectId}/issues/{issueId} — 단건 조회
- PATCH /projects/{projectId}/issues/{issueId} — 수정 (MEMBER/OWNER)
    - 변경 불가: 프로젝트, 생성자, 생성/수정일, 이슈키
- DELETE /projects/{projectId}/issues/{issueId} — 삭제 (OWNER)

## 이슈 상태 전환
- POST /projects/{projectId}/issues/{issueId}/transitions — 상태 변경
- body: { toStatusCode } (워크플로우 전이 검증)

## 이슈 라벨(선택)
- GET /projects/{projectId}/labels
- POST /projects/{projectId}/labels — { name, color? }
- PUT /projects/{projectId}/issues/{issueId}/labels — 이슈 라벨 일괄 치환 ["bug","backend"]

## 이슈 댓글/Comments
- POST /projects/{projectId}/issues/{issueId}/comments — 작성 (MEMBER/OWNER)
    - body: { body }
- GET /projects/{projectId}/issues/{issueId}/comments — 목록
- PATCH /projects/{projectId}/issues/{issueId}/comments/{commentId} — 수정(작성자 본인)
- DELETE /projects/{projectId}/issues/{issueId}/comments/{commentId} — 삭제(작성자 본인/OWNER)

## 관찰자/Watchers
- 자동 규칙(생성자/담당자/댓글 작성자) + 수동 추가/제거
- GET /projects/{projectId}/issues/{issueId}/watchers
- POST /projects/{projectId}/issues/{issueId}/watchers — 본인 추가(VIEWER 가능) 또는 OWNER가 타인 추가
    - body: { userId? } (없으면 본인)
- DELETE /projects/{projectId}/issues/{issueId}/watchers/{userId} — 본인/OWNER 제거

## 이슈 히스토리 (옵션)
- GET /projects/{projectId}/issues/{issueId}/history — 이벤트/필드 변경 내역 (프로젝트 멤버만)

## 알림/Notifications (옵션)
(명세: “자신 관련 이벤트 시 관찰자에게 이메일 발송, 본인은 제외, 목록 조회 가능”)
- 목록(내 인박스):
- GET /notifications
    - 필터: read=false|true, type=, projectId=, since=,
    - 페이지: cursor,limit 또는 page,size
- 읽음 표시:
    - POST /notifications/{receiverId}/read
- 모두 읽음:
    - POST /notifications/read-all
- 삭제(소프트, 선택):
    - DELETE /notifications/{receiverId}
- 테스트/재전송(옵션, 관리자/운영자):
    - POST /notifications/{receiverId}/resend?channel=email
- 이메일 발송은 서버에서 비동기로 트리거(큐/워커). “본인이 이벤트 발생자면 제외” 로직은 서버에서 필터링.
