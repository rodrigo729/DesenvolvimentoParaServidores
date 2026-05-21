-- ==============================================
-- BANCO DE DADOS - SISTEMA HOSPITAL
-- Execute este script no MySQL antes de rodar o projeto
-- ==============================================

CREATE DATABASE IF NOT EXISTS hospital;
USE hospital;

-- Tabela de usuários do sistema (login)
CREATE TABLE IF NOT EXISTS usuario (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    usuario  VARCHAR(50)  NOT NULL UNIQUE,
    senha    VARCHAR(32)  NOT NULL  -- MD5
);

-- Tabela de pacientes
CREATE TABLE IF NOT EXISTS paciente (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    nome           VARCHAR(100) NOT NULL,
    cpf            VARCHAR(14)  NOT NULL UNIQUE,
    prontuario     VARCHAR(20)  NOT NULL UNIQUE,
    setor          VARCHAR(100) NOT NULL,
    indice_saude   DOUBLE       DEFAULT 0.0
);

-- Tabela de médicos
CREATE TABLE IF NOT EXISTS medico (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(100)   NOT NULL,
    cpf           VARCHAR(14)    NOT NULL UNIQUE,
    crm           VARCHAR(20)    NOT NULL UNIQUE,
    especialidade VARCHAR(100)   NOT NULL,
    salario       DOUBLE         DEFAULT 0.0
);

-- Usuário padrão para testes (senha: 123456 em MD5)
INSERT INTO usuario (nome, usuario, senha)
VALUES ('Administrador', 'admin', MD5('123456'));
