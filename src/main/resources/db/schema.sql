CREATE TABLE IF NOT EXISTS login (
    id          BIGSERIAL PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS todo (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(100) NOT NULL,
    content     VARCHAR(1000),
    name        VARCHAR(50),
    username    VARCHAR(50)  NOT NULL,
    start_date  TIMESTAMP,
    end_date    TIMESTAMP,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

ALTER TABLE todo ADD CONSTRAINT fk_todo_username 
    FOREIGN KEY (username) REFERENCES login(username);

CREATE INDEX IF NOT EXISTS idx_todo_username ON todo(username);
spring.sql.init.mode=always
spring.sql.init.schema-locations=classpath:db/schema.sql