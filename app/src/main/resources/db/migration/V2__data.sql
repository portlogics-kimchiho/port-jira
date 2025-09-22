INSERT INTO users (email, name, nickname) VALUES
                                              ('user01@example.com', '김민수', '작은별'),
                                              ('user02@example.com', '이지훈', '귀여운달'),
                                              ('user03@example.com', '박서연', '푸른꽃'),
                                              ('user04@example.com', '최현우', '빨간바람'),
                                              ('user05@example.com', '정도윤', '달콤한강아지'),
                                              ('user06@example.com', '조지은', '깊은고양이'),
                                              ('user07@example.com', '강예린', '밝은나무'),
                                              ('user08@example.com', '윤하준', '즐거운하늘'),
                                              ('user09@example.com', '임수빈', '행복한구름'),
                                              ('user10@example.com', '한시우', '순한햇살'),
                                              ('user11@example.com', '황유진', '미운과자'),
                                              ('user12@example.com', '김하늘', '어린봄'),
                                              ('user13@example.com', '이지원', '순진한여름'),
                                              ('user14@example.com', '박태현', '어리석은가을'),
                                              ('user15@example.com', '최연우', '사랑스러운겨울'),
                                              ('user16@example.com', '정주원', '파랑춤'),
                                              ('user17@example.com', '조기', '초록메아리'),
                                              ('user18@example.com', '강치', '작은바보'),
                                              ('user19@example.com', '윤종', '귀여운어린이'),
                                              ('user20@example.com', '임민수', '푸른아기'),
                                              ('user21@example.com', '한지훈', '빨간가'),
                                              ('user22@example.com', '황서연', '달콤한나'),
                                              ('user23@example.com', '김현우', '깊은다'),
                                              ('user24@example.com', '이지은', '밝은바람'),
                                              ('user25@example.com', '박예린', '즐거운꽃'),
                                              ('user26@example.com', '최하준', '행복한달'),
                                              ('user27@example.com', '정수빈', '순한별'),
                                              ('user28@example.com', '조시우', '미운나무'),
                                              ('user29@example.com', '강유진', '어린구름'),
                                              ('user30@example.com', '윤하늘', '순진한햇살'),
                                              ('user31@example.com', '임지원', '어리석은강아지'),
                                              ('user32@example.com', '한태현', '사랑스러운고양이'),
                                              ('user33@example.com', '황연우', '파랑별'),
                                              ('user34@example.com', '김주원', '초록달'),
                                              ('user35@example.com', '이지훈', '작은꽃'),
                                              ('user36@example.com', '박서연', '귀여운바람'),
                                              ('user37@example.com', '최현우', '푸른강아지'),
                                              ('user38@example.com', '정도윤', '빨간고양이'),
                                              ('user39@example.com', '조지은', '달콤한나무'),
                                              ('user40@example.com', '강예린', '깊은하늘'),
                                              ('user41@example.com', '윤하준', '밝은구름'),
                                              ('user42@example.com', '임수빈', '즐거운햇살'),
                                              ('user43@example.com', '한시우', '행복한과자'),
                                              ('user44@example.com', '황유진', '순한봄'),
                                              ('user45@example.com', '김하늘', '미운여름'),
                                              ('user46@example.com', '이지원', '어린가을'),
                                              ('user47@example.com', '박태현', '순진한겨울'),
                                              ('user48@example.com', '최연우', '어리석은춤'),
                                              ('user49@example.com', '정주원', '사랑스러운메아리'),
                                              ('user50@example.com', '조기', '파랑바보');

-- 관리자 3명
INSERT INTO user_roles (user_id, role)
VALUES
    (1, 'ROLE_ADMIN'),
    (2, 'ROLE_ADMIN'),
    (3, 'ROLE_ADMIN');

-- 나머지 유저들
INSERT INTO user_roles (user_id, role)
SELECT id, 'ROLE_USER'
FROM users
WHERE id >= 1;

INSERT INTO projects ("key", name, description, created_by)
VALUES
    ('NLI', '차세대 물류 혁신', '차세대 물류 시스템과 프로세스를 혁신하기 위한 프로젝트', 1),
    ('SHP', '스마트 헬스케어 플랫폼', '스마트 헬스케어 서비스 및 플랫폼 개발 프로젝트', 1);


-- 1번 프로젝트 OWNER
INSERT INTO project_members (project_id, user_id, project_role)
VALUES
    (1, 1, 'OWNER'),
    (1, 2, 'OWNER');

-- 1번 프로젝트 MEMBER
INSERT INTO project_members (project_id, user_id, project_role)
SELECT 1, id, 'MEMBER'
FROM users
WHERE id BETWEEN 4 AND 20;

-- 1번 프로젝트 VIEWER
INSERT INTO project_members (project_id, user_id, project_role)
SELECT 1, id, 'VIEWER'
FROM users
WHERE id BETWEEN 21 AND 25;

-- 2번 프로젝트 OWNER
INSERT INTO project_members (project_id, user_id, project_role)
VALUES (2, 3, 'OWNER');

-- 2번 프로젝트 MEMBER
INSERT INTO project_members (project_id, user_id, project_role)
SELECT 2, id, 'MEMBER'
FROM users
WHERE id BETWEEN 26 AND 45;

-- 2번 프로젝트 VIEWER
INSERT INTO project_members (project_id, user_id, project_role)
SELECT 2, id, 'VIEWER'
FROM users
WHERE id BETWEEN 46 AND 50;

INSERT INTO project_workflows (project_id, name, is_current)
VALUES
    (1, '차세대 물류 혁신 워크플로우', TRUE),
    (2, '스마트 헬스케어 플랫폼 워크플로우', TRUE);


-- 1번 워크플로우 (id=1 이라고 가정)
INSERT INTO workflow_statuses (workflow_id, code, name, sort_order)
VALUES
    (1, 'TODO', '할 일', 1),
    (1, 'IN_PROGRESS', '진행 중', 2),
    (1, 'IN_REVIEW', '리뷰 중', 3),
    (1, 'QA_TEST', 'QA 테스트', 4),
    (1, 'DONE', '완료', 5);

-- 2번 워크플로우 (id=2 라고 가정)
INSERT INTO workflow_statuses (workflow_id, code, name, sort_order)
VALUES
    (2, 'TODO', '할 일', 1),
    (2, 'IN_PROGRESS', '진행 중', 2),
    (2, 'DONE', '완료', 3);


-- 프로젝트 1 이슈 20개
INSERT INTO issues (project_id, issue_number, type, status, priority, title, description, reporter_id, assignee_id, story_points, start_date, due_date, end_date)
VALUES
    (1, 1, 'TASK', 'TODO', 'HIGH', '물류센터 재고 관리 시스템 설계', '실시간 재고 파악 기능 설계', 1, 4, 5, NULL, now() + interval '7 day', NULL),
    (1, 2, 'BUG', 'IN_PROGRESS', 'CRITICAL', '입고 처리 지연 버그 수정', '입고 처리 시 지연 발생', 2, 5, 3, now() - interval '1 day', now() + interval '3 day', NULL),
    (1, 3, 'STORY', 'IN_REVIEW', 'MEDIUM', '자동 배차 알고리즘 개선', '배차 효율성 개선', 1, 6, 8, now() - interval '3 day', now() + interval '2 day', NULL),
    (1, 4, 'TASK', 'QA_TEST', 'HIGH', '운송 추적 기능 QA', 'GPS 추적 모듈 QA 진행', 4, 7, 5, now() - interval '6 day', now() + interval '1 day', NULL),
    (1, 5, 'TASK', 'DONE', 'LOW', 'DB 인덱스 최적화', '쿼리 속도 개선 완료', 2, 8, 2, now() - interval '9 day', now() - interval '3 day', now() - interval '3 day'),
    (1, 6, 'TASK', 'TODO', 'MEDIUM', '물류센터 CCTV 모니터링 시스템 검토', 'AI 기반 모니터링 가능성 조사', 1, 9, 3, NULL, now() + interval '5 day', NULL),
    (1, 7, 'BUG', 'IN_PROGRESS', 'HIGH', '배송 경로 최적화 오류 수정', '경로 계산 시 누락 문제', 2, 10, 4, now(), now() + interval '4 day', NULL),
    (1, 8, 'STORY', 'IN_REVIEW', 'MEDIUM', '차량 IoT 센서 연동', '차량 위치/상태 데이터 수집 기능', 4, 11, 6, now() - interval '2 day', now() + interval '3 day', NULL),
    (1, 9, 'TASK', 'QA_TEST', 'HIGH', '실시간 알림 서비스 QA', '배송 지연 알림 기능 QA 진행', 1, 12, 5, now() - interval '5 day', now() + interval '1 day', NULL),
    (1, 10, 'TASK', 'DONE', 'LOW', '테이블 파티셔닝 적용', '대규모 데이터 성능 최적화 완료', 2, 13, 2, now() - interval '11 day', now() - interval '5 day', now() - interval '5 day'),
    (1, 11, 'TASK', 'TODO', 'MEDIUM', '창고 로봇 연동 검토', '로봇 API 연동 방안 조사', 1, 14, 3, NULL, now() + interval '6 day', NULL),
    (1, 12, 'BUG', 'IN_PROGRESS', 'CRITICAL', '출고 지연 버그 수정', '출고 처리 시 시간초과 오류', 2, 15, 4, now() - interval '1 day', now() + interval '3 day', NULL),
    (1, 13, 'STORY', 'IN_REVIEW', 'HIGH', '배송 ETA 알고리즘 개선', 'ETA 계산 정확도 향상', 4, 16, 5, now() - interval '4 day', now() + interval '2 day', NULL),
    (1, 14, 'TASK', 'QA_TEST', 'MEDIUM', '물류 앱 푸시 알림 QA', '안드로이드/iOS 동시 QA', 1, 17, 3, now() - interval '4 day', now() + interval '1 day', NULL),
    (1, 15, 'TASK', 'DONE', 'LOW', 'ETL 파이프라인 로그 개선', '모니터링 로그 추가 완료', 2, 18, 2, now() - interval '7 day', now() - interval '2 day', now() - interval '2 day'),
    (1, 16, 'TASK', 'TODO', 'MEDIUM', 'API Gateway 성능 테스트', '성능 부하 테스트 계획', 1, 19, 3, NULL, now() + interval '7 day', NULL),
    (1, 17, 'BUG', 'IN_PROGRESS', 'CRITICAL', 'MQTT 메시지 누락 버그 수정', '센서 데이터 누락 발생', 2, 20, 5, now(), now() + interval '4 day', NULL),
    (1, 18, 'STORY', 'IN_REVIEW', 'HIGH', '블록체인 기반 추적 PoC', '블록체인 활용 가능성 검토', 4, 6, 6, now() - interval '3 day', now() + interval '2 day', NULL),
    (1, 19, 'TASK', 'QA_TEST', 'MEDIUM', '통합 모니터링 대시보드 QA', 'Grafana 대시보드 QA 진행', 1, 7, 4, now() - interval '4 day', now() + interval '1 day', NULL),
    (1, 20, 'TASK', 'DONE', 'LOW', '테스트 데이터 마스킹 적용', '개인정보 보호 처리 완료', 2, 8, 2, now() - interval '8 day', now() - interval '2 day', now() - interval '2 day');

-- 프로젝트 2 이슈 20개
INSERT INTO issues (project_id, issue_number, type, status, priority, title, description, reporter_id, assignee_id, story_points, start_date, due_date, end_date)
VALUES
    (2, 1, 'TASK', 'TODO', 'HIGH', '환자 포털 UX 개선', '로그인 및 진료 이력 화면 개선', 3, 26, 5, NULL, now() + interval '10 day', NULL),
    (2, 2, 'BUG', 'IN_PROGRESS', 'CRITICAL', '심박수 데이터 누락 수정', '웨어러블 기기 연동 문제 해결', 3, 27, 3, now() - interval '1 day', now() + interval '5 day', NULL),
    (2, 3, 'STORY', 'DONE', 'MEDIUM', 'AI 진단 추천 기능 릴리즈', '의료 데이터 기반 진단 추천', 3, 28, 8, now() - interval '12 day', now() - interval '2 day', now() - interval '2 day'),
    (2, 4, 'TASK', 'TODO', 'LOW', '의료 데이터 암호화 모듈 검토', '환자 데이터 암호화 조사', 29, NULL, 3, NULL, now() + interval '14 day', NULL),
    (2, 5, 'TASK', 'IN_PROGRESS', 'HIGH', '모바일 앱 다크모드 지원', '환자 포털 앱 다크모드 구현', 3, 30, 5, now() - interval '1 day', now() + interval '7 day', NULL),
    (2, 6, 'TASK', 'TODO', 'MEDIUM', '원격진료 예약 시스템 설계', '예약 프로세스 설계 검토', 26, 31, 5, NULL, now() + interval '12 day', NULL),
    (2, 7, 'BUG', 'IN_PROGRESS', 'HIGH', '혈압 데이터 동기화 오류 수정', 'IoT 혈압계 연동 버그', 3, 32, 3, now() - interval '1 day', now() + interval '4 day', NULL),
    (2, 8, 'STORY', 'DONE', 'MEDIUM', '환자 커뮤니티 기능 개발', '포럼형 환자 커뮤니티 1차 완료', 26, 33, 6, now() - interval '8 day', now() - interval '3 day', now() - interval '3 day'),
    (2, 9, 'TASK', 'TODO', 'LOW', '헬스케어 지표 리포트 기획', '정기 리포트 설계안 작성', 28, NULL, 2, NULL, now() + interval '15 day', NULL),
    (2, 10, 'TASK', 'IN_PROGRESS', 'HIGH', '데이터 레이크 구축', '의료 데이터 통합 저장소 구축', 3, 34, 5, now() - interval '3 day', now() + interval '5 day', NULL),
    (2, 11, 'BUG', 'TODO', 'CRITICAL', '환자 앱 알림 미수신 오류', 'FCM 알림 누락 현상 조사', 26, 35, 4, NULL, now() + interval '7 day', NULL),
    (2, 12, 'STORY', 'DONE', 'HIGH', '환자 프로필 확장 기능', '건강 이력 입력 기능 확장', 3, 36, 7, now() - interval '10 day', now() - interval '2 day', now() - interval '2 day'),
    (2, 13, 'TASK', 'IN_PROGRESS', 'MEDIUM', '의료 영상 업로드 기능', 'X-ray, MRI 데이터 업로드', 27, 37, 5, now() - interval '1 day', now() + interval '6 day', NULL),
    (2, 14, 'BUG', 'TODO', 'HIGH', '로그인 세션 만료 버그', '세션이 비정상적으로 짧음', 26, 38, 3, NULL, now() + interval '4 day', NULL),
    (2, 15, 'TASK', 'DONE', 'LOW', 'CI/CD 파이프라인 구성', '자동 배포 환경 구성 완료', 3, 39, 4, now() - interval '15 day', now() - interval '5 day', now() - interval '5 day'),
    (2, 16, 'TASK', 'TODO', 'MEDIUM', '데이터 백업 정책 수립', '주기적 백업 설계 검토', 28, NULL, 2, NULL, now() + interval '9 day', NULL),
    (2, 17, 'BUG', 'IN_PROGRESS', 'CRITICAL', '의료기기 API 응답 지연', '응답 시간 10초 이상 지연', 3, 40, 5, now() - interval '2 day', now() + interval '5 day', NULL),
    (2, 18, 'STORY', 'DONE', 'HIGH', '의료진 대시보드 개발', '의사 전용 관리 대시보드 완료', 27, 41, 8, now() - interval '8 day', now() - interval '2 day', now() - interval '2 day'),
    (2, 19, 'TASK', 'TODO', 'LOW', '의료 데이터 거버넌스 문서화', '표준 운영 규정 작성', 26, NULL, 3, NULL, now() + interval '20 day', NULL),
    (2, 20, 'TASK', 'IN_PROGRESS', 'HIGH', '모바일 앱 성능 최적화', '앱 로딩 속도 개선', 3, 42, 5, now() - interval '2 day', now() + interval '5 day', NULL);

-- 프로젝트 1: 차세대 물류 혁신
INSERT INTO labels (project_id, name, color)
VALUES
    (1, '버그', '#FF3B30'),
    (1, '개선', '#0A84FF'),
    (1, '긴급', '#FF9F0A'),
    (1, '프론트엔드', '#34C759'),
    (1, '백엔드', '#AF52DE'),
    (1, '데이터', '#5AC8FA'),
    (1, '인프라', '#FF2D55'),
    (1, '알고리즘', '#5856D6'),
    (1, 'QA', '#FFCC00'),
    (1, '문서', '#8E8E93');

-- 프로젝트 2: 스마트 헬스케어 플랫폼
INSERT INTO labels (project_id, name, color)
VALUES
    (2, '버그', '#FF3B30'),
    (2, '개선', '#0A84FF'),
    (2, '긴급', '#FF9F0A'),
    (2, '모바일', '#34C759'),
    (2, '보안', '#AF52DE'),
    (2, '데이터', '#5AC8FA'),
    (2, '인프라', '#FF2D55'),
    (2, 'AI', '#5856D6'),
    (2, '의료기기', '#FF9500'),
    (2, '문서', '#8E8E93');

-- 각 이슈에 라벨 1개 랜덤 부여
INSERT INTO issue_labels (issue_id, label_id)
SELECT i.id, l1.id
FROM issues i
         JOIN LATERAL (
    SELECT id
    FROM labels
    WHERE project_id = i.project_id
    ORDER BY random()
    LIMIT 1
    ) AS l1 ON TRUE
         LEFT JOIN issue_labels il ON il.issue_id = i.id AND il.label_id = l1.id
WHERE il.issue_id IS NULL;

-- 60% 확률로 라벨 1개 더 부여 (이미 붙은 라벨은 제외)
INSERT INTO issue_labels (issue_id, label_id)
SELECT i.id, l2.id
FROM issues i
         JOIN LATERAL (
    SELECT id
    FROM labels
    WHERE project_id = i.project_id
    ORDER BY random()
    LIMIT 1
    ) AS l2 ON TRUE
         LEFT JOIN issue_labels il ON il.issue_id = i.id AND il.label_id = l2.id
WHERE il.issue_id IS NULL
  AND random() < 0.60;

-- 1) 모든 이슈에 기본 코멘트 1개 (작성자: 해당 프로젝트의 OWNER/MEMBER 중 랜덤)
INSERT INTO comments (issue_id, author_id, body, created_at, updated_at)
SELECT
    i.id,
    pm.user_id,
    CASE i.status
        WHEN 'TODO'         THEN '요구사항 정리 후 착수 예정입니다.'
        WHEN 'IN_PROGRESS'  THEN '현재 진행 중입니다. 오늘 중 중간 점검 한번 공유하겠습니다.'
        WHEN 'IN_REVIEW'    THEN 'PR 올렸습니다. 리뷰 부탁드립니다. (관련 내용은 이슈 설명 참조)'
        WHEN 'QA_TEST'      THEN 'QA 시나리오 기준으로 테스트 중입니다. 결과 정리해서 공유하겠습니다.'
        WHEN 'DONE'         THEN '작업/배포 완료했습니다. 추가 이슈 있으면 댓글 주세요.'
        ELSE '상태 확인 중입니다.'
        END AS body,
    COALESCE(i.start_date,  i.created_at) + (random() * interval '12 hours'),
    COALESCE(i.start_date,  i.created_at) + (random() * interval '12 hours')
FROM issues i
         JOIN LATERAL (
    SELECT user_id
    FROM project_members
    WHERE project_id = i.project_id
      AND project_role IN ('OWNER','MEMBER')
    ORDER BY random()
    LIMIT 1
    ) pm ON TRUE;

-- 2) 추가 코멘트: issue_number % 3 = 0 인 이슈에 1개 더
INSERT INTO comments (issue_id, author_id, body, created_at, updated_at)
SELECT
    i.id,
    pm.user_id,
    CASE i.type
        WHEN 'BUG'   THEN '관련 로그와 스택트레이스 확인했습니다. 원인 후보 2가지 정리했습니다.'
        WHEN 'STORY' THEN '요건 범위 재확인했고, 세부 태스크로 쪼갰습니다. 진행 일정 공유드릴게요.'
        ELSE             '스크린샷/재현 절차 첨부했습니다. 검토 부탁드립니다.'
        END AS body,
    COALESCE(i.start_date,  i.created_at) + (interval '1 day') + (random() * interval '8 hours'),
    COALESCE(i.start_date,  i.created_at) + (interval '1 day') + (random() * interval '8 hours')
FROM issues i
         JOIN LATERAL (
    SELECT user_id
    FROM project_members
    WHERE project_id = i.project_id
      AND project_role IN ('OWNER','MEMBER')
    ORDER BY random()
    LIMIT 1
    ) pm ON TRUE
WHERE (i.issue_number % 3) = 0;

-- 3) 추가 코멘트: issue_number % 5 = 0 인 이슈에 또 1개 더
INSERT INTO comments (issue_id, author_id, body, created_at, updated_at)
SELECT
    i.id,
    pm.user_id,
    CASE i.status
        WHEN 'TODO'         THEN '선행 의존 이슈 확인 중입니다. 차질 없도록 일정 조정하겠습니다.'
        WHEN 'IN_PROGRESS'  THEN '진행 중 이슈와 충돌 가능성 있어 협의 필요합니다. 관련자 멘션 드렸어요.'
        WHEN 'IN_REVIEW'    THEN '리뷰 코멘트 반영해서 수정했습니다. 한 번 더 확인 부탁드립니다.'
        WHEN 'QA_TEST'      THEN '경계값/에러 케이스 추가 테스트 계획입니다. 내일 오전까지 결과 드릴게요.'
        WHEN 'DONE'         THEN '릴리즈 노트에 반영 완료했습니다. 모니터링 중 특이사항 없습니다.'
        ELSE '추가 확인 사항 정리해서 공유드리겠습니다.'
        END AS body,
    COALESCE(i.start_date,  i.created_at) + (interval '2 days') + (random() * interval '8 hours'),
    COALESCE(i.start_date,  i.created_at) + (interval '2 days') + (random() * interval '8 hours')
FROM issues i
         JOIN LATERAL (
    SELECT user_id
    FROM project_members
    WHERE project_id = i.project_id
      AND project_role IN ('OWNER','MEMBER')
    ORDER BY random()
    LIMIT 1
    ) pm ON TRUE
WHERE (i.issue_number % 5) = 0;

insert into issue_watchers (issue_id, user_id)
select id, reporter_id from issues where reporter_id is not null
union all
select id, assignee_id from issues where assignee_id is not null
;
