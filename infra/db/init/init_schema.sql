-- Esquema inicial de plataformaincidencias
-- PostgreSQL 16 + PostGIS 3.5
-- Convenciones: comentarios y descripciones en castellano, atributos, codigos y tablas en inglés,
-- singular, snake_case, timestamptz para fechas
-- Enums guardados como varchar + CHECK

CREATE EXTENSION IF NOT EXISTS postgis;

-- USUARIOS, ROLES, PERMISOS Y CLAVES

CREATE TABLE role (
    id smallint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code varchar(30) NOT NULL UNIQUE,
    description varchar(200)
);

CREATE TABLE permission (
    id smallint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code varchar(60) NOT NULL UNIQUE,
    description varchar(200)
);

CREATE TABLE role_permission (
    role_id smallint NOT NULL REFERENCES role (id),
    permission_id smallint NOT NULL REFERENCES permission (id),
    PRIMARY KEY (role_id, permission_id)
);

CREATE TABLE app_user (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username varchar(50) NOT NULL,
    email varchar(254) NOT NULL,
    alias varchar(50),
    role_id smallint NOT NULL REFERENCES role (id),
    password_hash varchar(100),
    password_changed_at timestamptz,
    keycloak_id varchar(64) UNIQUE,
    enabled boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT now(),
    CONSTRAINT ck_app_user_credentials
        CHECK (password_hash IS NOT NULL OR keycloak_id IS NOT NULL)
);
CREATE UNIQUE INDEX uq_app_user_username_lower ON app_user (lower(username));
CREATE UNIQUE INDEX uq_app_user_email_lower ON app_user (lower(email));
CREATE INDEX ix_app_user_role ON app_user (role_id);

CREATE TABLE password_reset_token (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id bigint NOT NULL REFERENCES app_user (id),
    token_hash varchar(64) NOT NULL UNIQUE,
    expires_at timestamptz NOT NULL,
    used_at timestamptz,
    created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_password_reset_token_user ON password_reset_token (user_id);

CREATE TABLE device_token (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id bigint NOT NULL REFERENCES app_user (id),
    token varchar(512) NOT NULL UNIQUE,
    platform varchar(20) NOT NULL DEFAULT 'ANDROID',
    created_at timestamptz NOT NULL DEFAULT now(),
    last_seen_at timestamptz,
    revoked_at timestamptz
);
CREATE INDEX ix_device_token_user ON device_token (user_id);

-- catalogos

CREATE TABLE municipality (
    id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ine_code varchar(5) NOT NULL UNIQUE,
    name varchar(100) NOT NULL
);

CREATE TABLE incident_status (
    id smallint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code varchar(30) NOT NULL UNIQUE,
    name varchar(100) NOT NULL,
    sort_order smallint NOT NULL DEFAULT 0,
    is_final boolean NOT NULL DEFAULT false
);

CREATE TABLE incident_type (
    id smallint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code varchar(30) NOT NULL UNIQUE,
    name varchar(100) NOT NULL
);

CREATE TABLE legal_norm (
    id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name varchar(200) NOT NULL,
    article varchar(50),
    url varchar(500)
);

CREATE TABLE procedure (
    id smallint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code varchar(40) NOT NULL UNIQUE,
    name varchar(150) NOT NULL,
    description text,
    kind varchar(20) NOT NULL,
    template_path varchar(300) NOT NULL,
    legal_norm_id int NOT NULL REFERENCES legal_norm (id),
    requires_overdue boolean NOT NULL DEFAULT false,
    max_days_to_act int,
    active boolean NOT NULL DEFAULT true,
    CONSTRAINT ck_procedure_kind
        CHECK (kind IN ('INITIAL', 'SUPPORT', 'FOLLOW_UP', 'APPEAL'))
);

CREATE TABLE procedure_next (
    procedure_id smallint NOT NULL REFERENCES procedure (id),
    next_procedure_id smallint NOT NULL REFERENCES procedure (id),
    PRIMARY KEY (procedure_id, next_procedure_id)
);

CREATE TABLE legal_deadline (
    id int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    municipality_id int NOT NULL REFERENCES municipality (id),
    incident_type_id smallint NOT NULL REFERENCES incident_type (id),
    procedure_id smallint NOT NULL REFERENCES procedure (id),
    days int NOT NULL CHECK (days > 0),
    business_days boolean NOT NULL DEFAULT true,
    legal_norm_id int NOT NULL REFERENCES legal_norm (id),
    UNIQUE (municipality_id, incident_type_id, procedure_id)
);

-- INCIDENCIAS

CREATE TABLE incident (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title varchar(150) NOT NULL,
    description text NOT NULL,
    location geography(Point, 4326) NOT NULL,
    address_text varchar(250),
    municipality_id int NOT NULL REFERENCES municipality (id),
    type_id smallint NOT NULL REFERENCES incident_type (id),
    status_id smallint NOT NULL REFERENCES incident_status (id),
    is_public boolean NOT NULL DEFAULT true,
    created_by bigint NOT NULL REFERENCES app_user (id),
    managed_by bigint REFERENCES app_user (id),
    created_at timestamptz NOT NULL DEFAULT now(),
    due_at timestamptz NOT NULL,
    resolved_at timestamptz,
    updated_at timestamptz
);
CREATE INDEX ix_incident_location ON incident USING GIST (location);
CREATE INDEX ix_incident_status ON incident (status_id);
CREATE INDEX ix_incident_muni_status ON incident (municipality_id, status_id);
CREATE INDEX ix_incident_due_at ON incident (due_at);
CREATE INDEX ix_incident_created_by ON incident (created_by);
CREATE INDEX ix_incident_managed_by ON incident (managed_by);

CREATE TABLE incident_status_history (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    from_status_id smallint REFERENCES incident_status (id),
    to_status_id smallint NOT NULL REFERENCES incident_status (id),
    changed_by bigint NOT NULL REFERENCES app_user (id),
    changed_at timestamptz NOT NULL DEFAULT now(),
    comment varchar(500)
);
CREATE INDEX ix_status_history_incident ON incident_status_history (incident_id, changed_at);

CREATE TABLE incident_assignment (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    agent_id bigint NOT NULL REFERENCES app_user (id),
    assigned_by bigint NOT NULL REFERENCES app_user (id),
    assigned_at timestamptz NOT NULL DEFAULT now(),
    unassigned_at timestamptz,
    note varchar(500)
);
CREATE INDEX ix_assignment_incident_agent ON incident_assignment (incident_id, agent_id);
CREATE INDEX ix_assignment_agent ON incident_assignment (agent_id);

CREATE TABLE incident_support (
    incident_id bigint NOT NULL REFERENCES incident (id),
    user_id bigint NOT NULL REFERENCES app_user (id),
    joined_at timestamptz NOT NULL DEFAULT now(),
    withdrawn_at timestamptz,
    PRIMARY KEY (incident_id, user_id)
);
CREATE INDEX ix_support_user ON incident_support (user_id);

CREATE TABLE attachment (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    uploaded_by bigint NOT NULL REFERENCES app_user (id),
    file_path varchar(300) NOT NULL,
    content_type varchar(100) NOT NULL,
    size_bytes bigint NOT NULL CHECK (size_bytes >= 0),
    sha256 char(64) NOT NULL,
    uploaded_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_attachment_incident ON attachment (incident_id);

-- ESCRITOS

CREATE TABLE filing (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    procedure_id smallint NOT NULL REFERENCES procedure (id),
    author_id bigint NOT NULL REFERENCES app_user (id),
    parent_filing_id bigint REFERENCES filing (id),
    is_main boolean NOT NULL DEFAULT false,
    registration_number varchar(30) NOT NULL UNIQUE,
    registered_at timestamptz NOT NULL,
    due_at timestamptz NOT NULL,
    content text,
    pdf_path varchar(300) NOT NULL,
    receipt_path varchar(300) NOT NULL,
    pdf_sha256 char(64) NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),
    CONSTRAINT uq_filing_incident_author_procedure
        UNIQUE (incident_id, author_id, procedure_id)
);
CREATE UNIQUE INDEX uq_filing_one_main_per_incident ON filing (incident_id) WHERE is_main;
CREATE INDEX ix_filing_due_at ON filing (due_at);
CREATE INDEX ix_filing_parent ON filing (parent_filing_id);

CREATE TABLE filing_attachment (
    filing_id bigint NOT NULL REFERENCES filing (id),
    attachment_id bigint NOT NULL REFERENCES attachment (id),
    PRIMARY KEY (filing_id, attachment_id)
);

CREATE TABLE filing_response (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    filing_id bigint NOT NULL REFERENCES filing (id),
    responded_by bigint NOT NULL REFERENCES app_user (id),
    body text NOT NULL,
    is_final boolean NOT NULL DEFAULT true,
    responded_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_filing_response_filing ON filing_response (filing_id);

-- RECOMENDACIONES IA

CREATE TABLE ai_recommendation (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    user_id bigint NOT NULL REFERENCES app_user (id),
    filing_id bigint REFERENCES filing (id),
    facts jsonb NOT NULL,
    prompt_version varchar(30) NOT NULL,
    model_name varchar(80),
    raw_response jsonb,
    recommended_procedure_id smallint REFERENCES procedure (id),
    justification text,
    cited_article varchar(100),
    alternatives jsonb,
    validation varchar(20) NOT NULL,
    validation_reason varchar(300),
    fallback_used boolean NOT NULL DEFAULT false,
    created_at timestamptz NOT NULL DEFAULT now(),
    reviewed_by bigint REFERENCES app_user (id),
    reviewed_at timestamptz,
    resulting_filing_id bigint REFERENCES filing (id),
    CONSTRAINT ck_ai_recommendation_validation
        CHECK (validation IN ('ACCEPTED', 'REJECTED', 'AI_ERROR'))
);
CREATE INDEX ix_ai_recommendation_incident ON ai_recommendation (incident_id);
CREATE INDEX ix_ai_recommendation_user ON ai_recommendation (user_id);

-- FORO
CREATE TABLE forum_post (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    incident_id bigint NOT NULL REFERENCES incident (id),
    author_id bigint NOT NULL REFERENCES app_user (id),
    parent_post_id bigint REFERENCES forum_post (id),
    body text NOT NULL,
    status varchar(20) NOT NULL DEFAULT 'VISIBLE',
    created_at timestamptz NOT NULL DEFAULT now(),
    edited_at timestamptz,
    moderated_by bigint REFERENCES app_user (id),
    moderated_at timestamptz,
    moderation_reason varchar(300),
    CONSTRAINT ck_forum_post_status
        CHECK (status IN ('VISIBLE', 'HIDDEN', 'DELETED'))
);
CREATE INDEX ix_forum_post_incident ON forum_post (incident_id, created_at);
CREATE INDEX ix_forum_post_parent ON forum_post (parent_post_id);

CREATE TABLE forum_report (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id bigint NOT NULL REFERENCES forum_post (id),
    reporter_id bigint NOT NULL REFERENCES app_user (id),
    reason varchar(300) NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),
    resolved_by bigint REFERENCES app_user (id),
    resolved_at timestamptz,
    UNIQUE (post_id, reporter_id)
);

-- DATOS INICIALES

INSERT INTO role (code, description) VALUES
    ('DEVELOPER', 'Miembro del equipo de desarrollo'),
    ('CITIZEN', 'Ciudadano que reporta incidencias'),
    ('ADMINISTRATION', 'Figura que administra incidencias y responde a escritos'),
    ('AGENT', 'Figura que moviliza servicios múblicos');

INSERT INTO incident_status (code, name, sort_order, is_final) VALUES
    ('OPEN', 'Abierta', 1, false),
    ('IN_MANAGEMENT','En gestión', 2, false),
    ('PENDING_REPAIR', 'Pendiente de arreglo',3, false),
    ('RESOLVED', 'Resuelta', 4, true);

INSERT INTO incident_type (code, name) VALUES
    ('LIGHTING', 'Alumbrado'),
    ('SIDEWALK', 'Acera y pavimento'),
    ('CLEANING', 'Limpieza'),
    ('STREET_FURNITURE', 'Mobiliario urbano');

-- Initial permission proposal (provisional, adjust as needed)
INSERT INTO permission (code, description) VALUES
    ('INCIDENT_CREATE', 'Reportar nueva incidencia'),
    ('INCIDENT_SUPPORT', 'Apoyar una incidencia'),
    ('INCIDENT_ASSIGN', 'Asignar agentes a una incidencia'),
    ('INCIDENT_CHANGE_STATUS', 'Cambiar el estado de una incidencia'),
    ('FILING_CREATE', 'Crear un escrito'),
    ('FILING_RESPOND', 'Responder a un escrito'),
    ('FORUM_POST', 'Escribir en el foro'),
    ('FORUM_MODERATE', 'Moderar comentarios del foro');

INSERT INTO role_permission (role_id, permission_id)
SELECT r.id, p.id FROM role r JOIN permission p ON
    (r.code = 'CITIZEN' AND p.code IN ('INCIDENT_CREATE','INCIDENT_SUPPORT','FILING_CREATE','FORUM_POST'))
 OR (r.code = 'ADMINISTRATION' AND p.code IN ('INCIDENT_ASSIGN','INCIDENT_CHANGE_STATUS','FILING_RESPOND',
                                              'FORUM_MODERATE'))
 OR (r.code = 'AGENT' AND p.code IN ('INCIDENT_CHANGE_STATUS'))
 OR (r.code = 'DEVELOPER');
