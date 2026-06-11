
DROP SCHEMA public CASCADE;
CREATE SCHEMA public;


CREATE TABLE "users" (
    id                  BIGSERIAL    PRIMARY KEY,
    username            VARCHAR(50)  NOT NULL UNIQUE,
    password            VARCHAR(255) NOT NULL,
    first_name          VARCHAR(50)  NOT NULL,
    last_name           VARCHAR(50)  NOT NULL,
    email               VARCHAR(255) NOT NULL UNIQUE,
    phone_number        VARCHAR(20),
    is_active           BOOLEAN      NOT NULL DEFAULT TRUE,
    account_non_expired BOOLEAN      NOT NULL DEFAULT TRUE,
    account_non_locked  BOOLEAN      NOT NULL DEFAULT TRUE,
    enabled             BOOLEAN      NOT NULL DEFAULT TRUE,
    last_login          TIMESTAMP,
    created_at          TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE role (
    id          BIGSERIAL   PRIMARY KEY,
    name        VARCHAR(50) NOT NULL,
    description VARCHAR(100),
    created_at  TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP,
    CONSTRAINT uk_role_name UNIQUE (name)
);


CREATE TABLE user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_role_user FOREIGN KEY (user_id) REFERENCES "users" (id),
    CONSTRAINT fk_user_role_role FOREIGN KEY (role_id) REFERENCES role (id)
);


CREATE TABLE provider (
    id           BIGSERIAL    PRIMARY KEY,
    contact_name VARCHAR(200),
    email        VARCHAR(100),
    phone_number VARCHAR(20),
    ci           VARCHAR(20),
    status       SMALLINT     NOT NULL DEFAULT 0,
    created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE mineral (
    id           BIGSERIAL   PRIMARY KEY,
    name         VARCHAR(20) NOT NULL,
    abbreviation VARCHAR(10) NOT NULL,
    status       SMALLINT    NOT NULL DEFAULT 0,
    created_at   TIMESTAMP   DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP   DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE stock (
    id         BIGSERIAL    PRIMARY KEY,
    name       VARCHAR(150) NOT NULL,
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE section (
    id           BIGSERIAL    PRIMARY KEY,
    stock_id     BIGINT,
    name         VARCHAR(150) NOT NULL,
    code         VARCHAR(50)  NOT NULL,
    code_counter VARCHAR(50)  NOT NULL,
    location     VARCHAR(150),
    section      VARCHAR(50)  NOT NULL,
    status       SMALLINT     NOT NULL DEFAULT 1,
    created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_section_stock FOREIGN KEY (stock_id) REFERENCES stock (id)
);


CREATE TABLE dump_truck (
    id           BIGSERIAL    PRIMARY KEY,
    plate        VARCHAR(20)  NOT NULL,
    driver       VARCHAR(200) NOT NULL,
    model        VARCHAR(100),
    phone_number VARCHAR(20),
    status       SMALLINT     NOT NULL DEFAULT 0,
    created_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE driver (
    id          BIGSERIAL    PRIMARY KEY,
    driver_name VARCHAR(150) NOT NULL,
    ci          VARCHAR(20)  NOT NULL,
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE cooperative (
    id                  BIGSERIAL    PRIMARY KEY,
    name                VARCHAR(150) NOT NULL,
    nim                 VARCHAR(20)  NOT NULL,
    area                VARCHAR(150),
    town                VARCHAR(150),
    town_code           VARCHAR(150),
    location            VARCHAR(150),
    regional_federation VARCHAR(150),
    insurance           VARCHAR(150),
    nit                 VARCHAR(50),
    status              SMALLINT     NOT NULL DEFAULT 1,
    created_at          TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE discount (
    id         BIGSERIAL    PRIMARY KEY,
    name       VARCHAR(150) NOT NULL,
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE cooperative_discount (
    id             BIGSERIAL PRIMARY KEY,
    discount_id    BIGINT    NOT NULL,
    cooperative_id BIGINT    NOT NULL,
    discount       DECIMAL(6, 3),
    CONSTRAINT fk_cooperative_discount_discount    FOREIGN KEY (discount_id)    REFERENCES discount    (id),
    CONSTRAINT fk_cooperative_discount_cooperative FOREIGN KEY (cooperative_id) REFERENCES cooperative (id)
);


CREATE TABLE batch (
    id                 BIGSERIAL    PRIMARY KEY,
    section_id         BIGINT,
    mineral_id         BIGINT,
    stock_section_code VARCHAR(20)  NOT NULL,
    code_counter       VARCHAR(50)  NOT NULL,
    status             SMALLINT     NOT NULL DEFAULT 0,
    creation_date      DATE,
    start_process      DATE,
    end_process        DATE,
    start_drying       DATE,
    end_drying         DATE,
    final_weight       DECIMAL(6, 3),
    final_law          DECIMAL(6, 3),
    created_at         TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_batch_section FOREIGN KEY (section_id) REFERENCES section (id),
    CONSTRAINT fk_batch_mineral FOREIGN KEY (mineral_id) REFERENCES mineral (id)
);


CREATE TABLE mineral_load (
    id                BIGSERIAL    PRIMARY KEY,
    batch_id          BIGINT,
    dump_truck_id     BIGINT,
    driver_id         BIGINT,
    provider_id       BIGINT,
    cooperative_id    BIGINT,
    internal_batch_id VARCHAR(20),
    ticket_id         VARCHAR(20),
    batch_date        DATE,
    gross_weight      DECIMAL(9, 3),
    net_weight        DECIMAL(9, 3),
    dump_truck_weight DECIMAL(9, 3),
    created_at        TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at        TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_load_batch       FOREIGN KEY (batch_id)       REFERENCES batch       (id),
    CONSTRAINT fk_dump_truck       FOREIGN KEY (dump_truck_id)  REFERENCES dump_truck  (id),
    CONSTRAINT fk_driver           FOREIGN KEY (driver_id)      REFERENCES driver      (id),
    CONSTRAINT fk_provider         FOREIGN KEY (provider_id)    REFERENCES provider    (id),
    CONSTRAINT fk_cooperative      FOREIGN KEY (cooperative_id) REFERENCES cooperative (id)
);


CREATE TABLE agreed_mineral_law (
    id              BIGSERIAL    PRIMARY KEY,
    mineral_load_id BIGINT,
    mineral_id      BIGINT,
    laboratory_code VARCHAR(20),
    laboratory_law  DECIMAL(6, 3),
    provider_law    DECIMAL(6, 3),
    agreed_law      DECIMAL(6, 3),
    created_at      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_agreed_load    FOREIGN KEY (mineral_load_id) REFERENCES mineral_load (id),
    CONSTRAINT fk_agreed_mineral FOREIGN KEY (mineral_id)      REFERENCES mineral      (id)
);


-- Seed data

INSERT INTO role (name, description, created_at) VALUES ('ADMIN', NULL, CURRENT_TIMESTAMP);
INSERT INTO role (name, description, created_at) VALUES ('USER',  NULL, CURRENT_TIMESTAMP);

INSERT INTO "users" (username, password, first_name, last_name, email, is_active, account_non_expired, account_non_locked, enabled)
VALUES (
    'admin',
    '$2a$10$i0jhI0cjwEUfvKVnh/Hp5uz6lz8gW/St7bq/LF5TNZINlN1or0A4O',
    'Admin',
    'User',
    'admin@gmail.com',
    TRUE, TRUE, TRUE, TRUE
);

INSERT INTO user_role (user_id, role_id) VALUES (1, 1);

INSERT INTO stock (name) VALUES ('ACOPIO 1');
INSERT INTO stock (name) VALUES ('ACOPIO 2');
