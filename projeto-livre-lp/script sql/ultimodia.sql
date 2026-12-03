DROP DATABASE IF EXISTS ultimo_dia;
CREATE DATABASE ultimo_dia CHARACTER SET utf8mb4;
USE ultimo_dia;

-- ========== TABELAS ==========

CREATE TABLE sobrevivente (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    nome              VARCHAR(100) NOT NULL,
    idade             INT NOT NULL,
    profissao         VARCHAR(80),
    nivel_experiencia INT DEFAULT 1,
    localizacao       VARCHAR(100),
    status            VARCHAR(30) DEFAULT 'Vivo'
);

CREATE TABLE item (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    peso       DOUBLE NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    descricao  VARCHAR(255)
);

CREATE TABLE arma (
    item_id      INT PRIMARY KEY,
    tipo         VARCHAR(50),
    dano         INT,
    durabilidade INT,
    FOREIGN KEY (item_id) REFERENCES item(id) ON DELETE CASCADE
);

CREATE TABLE suprimento (
    item_id   INT PRIMARY KEY,
    categoria VARCHAR(50),
    validade  VARCHAR(20),
    FOREIGN KEY (item_id) REFERENCES item(id) ON DELETE CASCADE
);

CREATE TABLE equipamento (
    item_id            INT PRIMARY KEY,
    categoria          VARCHAR(50),
    estado_conservacao VARCHAR(50),
    FOREIGN KEY (item_id) REFERENCES item(id) ON DELETE CASCADE
);

CREATE TABLE inventario (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    sobrevivente_id INT NOT NULL UNIQUE,
    FOREIGN KEY (sobrevivente_id) REFERENCES sobrevivente(id) ON DELETE CASCADE
);

CREATE TABLE inventario_item (
    inventario_id INT NOT NULL,
    item_id       INT NOT NULL,
    quantidade    INT NOT NULL DEFAULT 1,
    PRIMARY KEY (inventario_id, item_id),
    FOREIGN KEY (inventario_id) REFERENCES inventario(id) ON DELETE CASCADE,
    FOREIGN KEY (item_id)       REFERENCES item(id)       ON DELETE CASCADE
);

-- ========== DADOS DE TESTE ==========

INSERT INTO sobrevivente (nome, idade, profissao, nivel_experiencia, localizacao, status) VALUES
('Rick Santos',  34, 'Policial',   5, 'Abrigo Central', 'Vivo'),
('Maria Lima',   28, 'Médica',     3, 'Hospital',       'Vivo'),
('Carlos Souza', 45, 'Mecânico',   4, 'Oficina',        'Ferido');

INSERT INTO inventario (sobrevivente_id) VALUES (1), (2), (3);

-- Cada item = 1 linha em "item" + 1 linha na tabela filha.
-- LAST_INSERT_ID() devolve o id gerado pelo último INSERT.

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Machado', 2.5, 5, 'Machado de combate corpo a corpo');
INSERT INTO arma (item_id, tipo, dano, durabilidade)
VALUES (LAST_INSERT_ID(), 'Corpo a corpo', 40, 80);

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Pistola 9mm', 1.0, 3, 'Pistola semiautomática');
INSERT INTO arma (item_id, tipo, dano, durabilidade)
VALUES (LAST_INSERT_ID(), 'Arma de fogo', 55, 60);

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Água potável 1L', 1.0, 50, 'Garrafa de água mineral');
INSERT INTO suprimento (item_id, categoria, validade)
VALUES (LAST_INSERT_ID(), 'Água', '2028-12-31');

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Kit de primeiros socorros', 0.8, 10, 'Curativos, antisséptico e ataduras');
INSERT INTO suprimento (item_id, categoria, validade)
VALUES (LAST_INSERT_ID(), 'Medicamento', '2027-06-30');

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Lanterna tática', 0.4, 8, 'Lanterna LED recarregável');
INSERT INTO equipamento (item_id, categoria, estado_conservacao)
VALUES (LAST_INSERT_ID(), 'Iluminação', 'Bom');

INSERT INTO item (nome, peso, quantidade, descricao)
VALUES ('Rádio comunicador', 0.6, 4, 'Rádio de longo alcance');
INSERT INTO equipamento (item_id, categoria, estado_conservacao)
VALUES (LAST_INSERT_ID(), 'Comunicação', 'Regular');

-- Alguns itens já no inventário do Rick (id 1)
INSERT INTO inventario_item (inventario_id, item_id, quantidade) VALUES
(1, 2, 1),   -- Pistola
(1, 3, 5),   -- Água
(1, 5, 1);   -- Lanterna


SELECT * FROM arma;