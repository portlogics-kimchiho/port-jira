-- 0) 사용자
CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(255) NOT NULL UNIQUE,
    name       VARCHAR(100) NOT NULL,
    nickname   VARCHAR(100) NOT NULL,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    updated_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT uk_users_nickname UNIQUE (nickname)
);

-- 사용자 역할
-- 예: admin, member, guest 등
CREATE TABLE user_roles
(
    user_id    BIGINT       NOT NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE CASCADE,
    role       VARCHAR(20)  NOT NULL,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    PRIMARY KEY (user_id, role)
);


-- 1) 프로젝트
CREATE TABLE projects
(
    id          BIGSERIAL PRIMARY KEY,
    key         VARCHAR(32)  NOT NULL UNIQUE,
    name        VARCHAR(200) NOT NULL,
    description TEXT,
    created_by  BIGINT       REFERENCES users (id) ON UPDATE CASCADE ON DELETE SET NULL,
    created_at  TIMESTAMP(3) NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP(3) NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMP(3)
);

CREATE INDEX idx_projects_deleted_at ON projects (deleted_at);

-- 프로젝트 멤버/역할
CREATE TABLE project_members
(
    project_id   BIGINT       NOT NULL REFERENCES projects (id) ON UPDATE CASCADE ON DELETE CASCADE,
    user_id      BIGINT       NOT NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE CASCADE,
    project_role VARCHAR(20)  NOT NULL,
    created_at   TIMESTAMP(3) NOT NULL DEFAULT now(),
    PRIMARY KEY (project_id, user_id)
);

CREATE UNIQUE INDEX uk_project_members_user_role ON project_members (user_id, project_role);

-- 2) 이슈
CREATE TABLE issues
(
    id           BIGSERIAL PRIMARY KEY,
    project_id   BIGINT       NOT NULL REFERENCES projects (id) ON UPDATE CASCADE ON DELETE CASCADE,
    issue_number INT          NOT NULL,
    type         VARCHAR(20)  NOT NULL,
    status       VARCHAR(20)  NOT NULL DEFAULT 'TODO',
    priority     VARCHAR(20)  NOT NULL DEFAULT 'MEDIUM',
    title        VARCHAR(300) NOT NULL,
    description  TEXT,
    reporter_id  BIGINT       NOT NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE RESTRICT,
    assignee_id  BIGINT       REFERENCES users (id) ON UPDATE CASCADE ON DELETE SET NULL,
    story_points INT,
    start_date   TIMESTAMP(3), -- 실제 시작일
    due_date     TIMESTAMP(3), -- 마감 기한
    end_date     TIMESTAMP(3), -- 실제 종료일
    created_at   TIMESTAMP(3) NOT NULL DEFAULT now(),
    updated_at   TIMESTAMP(3) NOT NULL DEFAULT now(),
    deleted_at   TIMESTAMP(3),
    UNIQUE (project_id, issue_number)
);

CREATE INDEX idx_issues_project ON issues (project_id);
CREATE INDEX idx_issues_status ON issues (status);
CREATE INDEX idx_issues_assignee ON issues (assignee_id);
CREATE INDEX idx_issues_reporter ON issues (reporter_id);
CREATE INDEX idx_issues_updated_keyset ON issues (updated_at, id);

-- 라벨
CREATE TABLE labels
(
    id         BIGSERIAL PRIMARY KEY,
    project_id BIGINT REFERENCES projects (id) ON UPDATE CASCADE ON DELETE CASCADE,
    name       VARCHAR(64)  NOT NULL,
    color      VARCHAR(16),
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    UNIQUE (project_id, name)
);

CREATE INDEX idx_labels_project ON labels (project_id);

CREATE TABLE issue_labels
(
    issue_id BIGINT NOT NULL REFERENCES issues (id) ON UPDATE CASCADE ON DELETE CASCADE,
    label_id BIGINT NOT NULL REFERENCES labels (id) ON UPDATE CASCADE ON DELETE CASCADE,
    PRIMARY KEY (issue_id, label_id)
);

CREATE INDEX idx_il_label ON issue_labels (label_id);

-- 코멘트
CREATE TABLE comments
(
    id         BIGSERIAL PRIMARY KEY,
    issue_id   BIGINT       NOT NULL REFERENCES issues (id) ON UPDATE CASCADE ON DELETE CASCADE,
    author_id  BIGINT       NOT NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE RESTRICT,
    body       TEXT         NOT NULL,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    updated_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP(3)
);

CREATE INDEX idx_comments_issue ON comments (issue_id, created_at, id);
CREATE INDEX idx_comments_author ON comments (author_id);


-- 워처
CREATE TABLE issue_watchers
(
    issue_id   BIGINT       NOT NULL REFERENCES issues (id) ON UPDATE CASCADE ON DELETE CASCADE,
    user_id    BIGINT       NOT NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE CASCADE,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    PRIMARY KEY (issue_id, user_id)
);

CREATE INDEX idx_iw_user ON issue_watchers (user_id);

-- 워크플로
CREATE TABLE project_workflows
(
    id         BIGSERIAL PRIMARY KEY,
    project_id BIGINT       NOT NULL REFERENCES projects (id) ON UPDATE CASCADE ON DELETE CASCADE,
    name       VARCHAR(100) NOT NULL,
    is_current BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    UNIQUE (project_id, is_current) DEFERRABLE INITIALLY IMMEDIATE
);

CREATE INDEX idx_workflow_project ON project_workflows (project_id);

CREATE TABLE workflow_statuses
(
    id          BIGSERIAL PRIMARY KEY,
    workflow_id BIGINT       NOT NULL REFERENCES project_workflows (id) ON UPDATE CASCADE ON DELETE CASCADE,
    code        VARCHAR(64)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    sort_order  INT          NOT NULL DEFAULT 0,
    UNIQUE (workflow_id, code)
);

CREATE INDEX idx_ws_workflow ON workflow_statuses (workflow_id);

CREATE TABLE workflow_transitions
(
    id          BIGSERIAL PRIMARY KEY,
    workflow_id BIGINT      NOT NULL REFERENCES project_workflows (id) ON UPDATE CASCADE ON DELETE CASCADE,
    from_code   VARCHAR(64) NOT NULL,
    to_code     VARCHAR(64) NOT NULL,
    guard       VARCHAR(128),
    UNIQUE (workflow_id, from_code, to_code)
);

CREATE INDEX idx_wt_workflow ON workflow_transitions (workflow_id);

-- 스프린트
CREATE TABLE sprints
(
    id         BIGSERIAL PRIMARY KEY,
    project_id BIGINT       NOT NULL REFERENCES projects (id) ON UPDATE CASCADE ON DELETE CASCADE,
    name       VARCHAR(100) NOT NULL,
    start_date DATE         NOT NULL,
    end_date   DATE         NOT NULL,
    state      VARCHAR(20)  NOT NULL DEFAULT 'PLANNED'
        CHECK (state IN ('PLANNED', 'ACTIVE', 'CLOSED')),
    goal       VARCHAR(500),
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    updated_at TIMESTAMP(3) NOT NULL DEFAULT now()
);

CREATE INDEX idx_sprints_project ON sprints (project_id, state);

CREATE TABLE sprint_issues
(
    sprint_id  BIGINT       NOT NULL REFERENCES sprints (id) ON UPDATE CASCADE ON DELETE CASCADE,
    issue_id   BIGINT       NOT NULL REFERENCES issues (id) ON UPDATE CASCADE ON DELETE CASCADE,
    created_at TIMESTAMP(3) NOT NULL DEFAULT now(),
    PRIMARY KEY (sprint_id, issue_id)
);

CREATE INDEX idx_si_issue ON sprint_issues (issue_id);

-- 1) 이슈의 모든 이벤트(생성/수정/전환/담당자변경 등) 헤더
CREATE TABLE issue_events
(
    id         BIGSERIAL PRIMARY KEY,
    issue_id   BIGINT       NOT NULL REFERENCES issues (id) ON UPDATE CASCADE ON DELETE CASCADE,
    event_type VARCHAR(32)  NOT NULL
        CHECK (event_type IN ('CREATED', 'UPDATED', 'STATUS_CHANGED', 'ASSIGNEE_CHANGED', 'DELETED')),
    actor_id   BIGINT       NULL REFERENCES users (id) ON UPDATE CASCADE ON DELETE SET NULL, -- 누가 변경했는지(없으면 NULL)
    event_at   TIMESTAMP(3) NOT NULL DEFAULT now(),
    meta       JSONB        NULL                                                             -- 추가 메타(예: 요청ID, IP, 코멘트 사유 등) 저장용
);

CREATE INDEX idx_issue_events_issue_time ON issue_events (issue_id, event_at DESC);

-- 2) 필드 단위 변경 사항(어떤 컬럼이 어떻게 바뀌었는가)
CREATE TABLE issue_field_changes
(
    event_id   BIGINT      NOT NULL REFERENCES issue_events (id) ON UPDATE CASCADE ON DELETE CASCADE,
    field_name VARCHAR(64) NOT NULL,
    old_value  TEXT        NULL,
    new_value  TEXT        NULL,
    PRIMARY KEY (event_id, field_name)
);

-- 조회 편의를 위한 보조 인덱스(선택)
CREATE INDEX idx_ifc_field ON issue_field_changes (field_name);