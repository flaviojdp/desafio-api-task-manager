--liquibase formatted sql

--changeset flavio.de.paiva:1
--comment: Criando a tabela de usuários com suporte a Roles
CREATE TABLE users (
       id UUID DEFAULT RANDOM_UUID() PRIMARY KEY,
       name VARCHAR(255) NOT NULL,
       email VARCHAR(255) NOT NULL UNIQUE,
       password VARCHAR(255) NOT NULL,
       role VARCHAR(20) NOT NULL CHECK (role IN ('ADMIN', 'MEMBER')),
       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
--rollback DROP TABLE users;