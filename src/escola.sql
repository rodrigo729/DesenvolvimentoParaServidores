-- ==============================================
-- BANCO DE DADOS - SISTEMA ESCOLA
-- Execute este script no MySQL antes de rodar o projeto
-- ==============================================

CREATE DATABASE IF NOT EXISTS escola;
USE escola;

-- Tabela de usuários do sistema (login)
CREATE TABLE IF NOT EXISTS usuario (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    usuario  VARCHAR(50)  NOT NULL UNIQUE,
    senha    VARCHAR(32)  NOT NULL  -- MD5
);

-- Tabela de alunos
CREATE TABLE IF NOT EXISTS aluno (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    cpf        VARCHAR(14)  NOT NULL UNIQUE,
    matricula  VARCHAR(20)  NOT NULL UNIQUE,
    curso      VARCHAR(100) NOT NULL,
    nota_final DOUBLE       DEFAULT 0.0
);

-- Tabela de professores
CREATE TABLE IF NOT EXISTS professor (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100)   NOT NULL,
    cpf        VARCHAR(14)    NOT NULL UNIQUE,
    registro   VARCHAR(20)    NOT NULL UNIQUE,
    disciplina VARCHAR(100)   NOT NULL,
    salario    DOUBLE         DEFAULT 0.0
);

-- Usuário padrão para testes (senha: 123456 em MD5)
INSERT INTO usuario (nome, usuario, senha)
VALUES ('Administrador', 'admin', MD5('123456'));
