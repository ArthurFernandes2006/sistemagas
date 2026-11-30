-- -----------------------------------------------------------------------------
-- ATIVIDADE DE RECUPERAÇÃO 96 - SISTEMA DE CONTROLE DE COMÉRCIO DE GÁS
-- DDL + DML + DQL executados no MySQL.
--
-- Observação de integração: o JPA mapeia as três tabelas lógicas do estudo de
-- caso para os nomes físicos cliente_entity, botijao_entity e pedido_entity.
-- Os campos seguem o padrão snake_case gerado pelo Hibernate (id_cliente,
-- nome_cliente, etc.), mantendo compatibilidade com a aplicação Spring Boot.
-- -----------------------------------------------------------------------------

-- 1 comando DROP para limpar uma execução anterior.
DROP DATABASE IF EXISTS sistemagas;

CREATE DATABASE sistemagas
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE sistemagas;

-- -----------------------------------------------------------------------------
-- DDL - 3 tabelas relacionadas
-- -----------------------------------------------------------------------------

CREATE TABLE cliente_entity (
  id_cliente    INT AUTO_INCREMENT PRIMARY KEY,
  nome_cliente  VARCHAR(150) NOT NULL,
  telefone      VARCHAR(30)  NOT NULL,
  endereco      VARCHAR(200) NOT NULL,
  bairro        VARCHAR(80),
  ativo         BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE = InnoDB;

CREATE TABLE botijao_entity (
  id_botijao         INT AUTO_INCREMENT PRIMARY KEY,
  tipo_botijao       VARCHAR(80) NOT NULL,
  peso_botijao       DOUBLE NOT NULL,
  valor_unitario     DOUBLE NOT NULL,
  quantidade_estoque INT NOT NULL DEFAULT 0
) ENGINE = InnoDB;

CREATE TABLE pedido_entity (
  id_pedido      INT AUTO_INCREMENT PRIMARY KEY,
  id_cliente     INT NOT NULL,
  id_botijao     INT NOT NULL,
  data_pedido    DATE NOT NULL,
  status_pedido  BOOLEAN NOT NULL DEFAULT FALSE,
  CONSTRAINT fk_pedido_cliente
    FOREIGN KEY (id_cliente) REFERENCES cliente_entity (id_cliente),
  CONSTRAINT fk_pedido_botijao
    FOREIGN KEY (id_botijao) REFERENCES botijao_entity (id_botijao)
) ENGINE = InnoDB;

-- 1 alteração de estrutura: campo útil acrescentado ao cliente.
ALTER TABLE cliente_entity
  ADD COLUMN observacao VARCHAR(255) NULL AFTER bairro;

-- -----------------------------------------------------------------------------
-- DML - 3 INSERTs (pelo menos 3 registros válidos em cada tabela)
-- -----------------------------------------------------------------------------

INSERT INTO cliente_entity (nome_cliente, telefone, endereco, bairro, ativo) VALUES
  ('Ana Souza',        '(11) 98800-1001', 'Rua das Flores, 120',  'Centro',      TRUE),
  ('Carlos Oliveira',  '(11) 98800-1002', 'Av. Brasil, 450',      'Jardim Sul',  TRUE),
  ('Beatriz Lima',     '(11) 98800-1003', 'Rua do Comércio, 78',  'Vila Nova',   FALSE);

INSERT INTO botijao_entity (tipo_botijao, peso_botijao, valor_unitario, quantidade_estoque) VALUES
  ('P13', 13.0, 65.00, 40),
  ('P20', 20.0, 95.00, 25),
  ('P45', 45.0, 185.00, 12);

INSERT INTO pedido_entity (id_cliente, id_botijao, data_pedido, status_pedido) VALUES
  (1, 1, '2026-11-01', TRUE),
  (2, 2, '2026-11-02', FALSE),
  (3, 3, '2026-11-03', FALSE);

-- -----------------------------------------------------------------------------
-- DML - 3 UPDATEs (um em cada tabela)
-- -----------------------------------------------------------------------------

UPDATE cliente_entity
  SET telefone = '(11) 97777-1001', observacao = 'Cliente preferencial'
  WHERE id_cliente = 1;

UPDATE botijao_entity
  SET quantidade_estoque = 30
  WHERE id_botijao = 1;

UPDATE pedido_entity
  SET status_pedido = TRUE
  WHERE id_pedido = 2;

-- -----------------------------------------------------------------------------
-- DML - 3 DELETEs (ordem respeita as chaves estrangeiras)
-- -----------------------------------------------------------------------------

DELETE FROM pedido_entity  WHERE id_pedido = 3;
DELETE FROM botijao_entity WHERE id_botijao = 3;
DELETE FROM cliente_entity WHERE id_cliente = 3;

-- -----------------------------------------------------------------------------
-- DQL - 2 consultas por tabela (6 no total)
-- -----------------------------------------------------------------------------

-- Cliente: campos relevantes.
SELECT id_cliente, nome_cliente, telefone, bairro, ativo
FROM cliente_entity;

-- Cliente: critério de seleção e ordenação.
SELECT id_cliente, nome_cliente, telefone
FROM cliente_entity
WHERE ativo = TRUE
ORDER BY nome_cliente;

-- Botijão: campos relevantes.
SELECT id_botijao, tipo_botijao, peso_botijao, valor_unitario, quantidade_estoque
FROM botijao_entity;

-- Botijão: critério de estoque.
SELECT id_botijao, tipo_botijao, quantidade_estoque
FROM botijao_entity
WHERE quantidade_estoque > 0
ORDER BY quantidade_estoque DESC;

-- Pedido: campos relevantes.
SELECT id_pedido, id_cliente, id_botijao, data_pedido, status_pedido
FROM pedido_entity;

-- Pedido: pedidos pendentes em período.
SELECT id_pedido, id_cliente, data_pedido, status_pedido
FROM pedido_entity
WHERE status_pedido = FALSE
  AND data_pedido >= '2026-11-01'
ORDER BY data_pedido;

-- -----------------------------------------------------------------------------
-- Conferência das chaves estrangeiras
-- -----------------------------------------------------------------------------

SELECT TABLE_NAME, CONSTRAINT_NAME, COLUMN_NAME, REFERENCED_TABLE_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'sistemagas'
  AND REFERENCED_TABLE_NAME IS NOT NULL;
