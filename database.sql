

-- Feirantes principais
CREATE TABLE feirantes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cgm INTEGER,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    telefone VARCHAR(50),
    dono_numero VARCHAR(255)             -- Caso o dono seja diferente do cadastrado
);

-- Feiras (locais onde ocorrem)
CREATE TABLE feiras (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

-- Relaciona feirantes com feiras
CREATE TABLE feirante_feira (
    id INTEGER PRIMARY KEY,
    feirante_id INTEGER,
    feira_id INT,
    numero_barraca VARCHAR(50),
    FOREIGN KEY (feirante_id) REFERENCES feirantes(id),
    FOREIGN KEY (feira_id) REFERENCES feiras(id)
);

-- Produtos comercializados
CREATE TABLE produtos (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(100) UNIQUE
);

-- Relaciona feirantes com produtos
CREATE TABLE feirante_produto (
    id INTEGER PRIMARY KEY,
    feirante_id INTEGER,
    produto_id INT,
    FOREIGN KEY (feirante_id) REFERENCES feirantes(id),
    FOREIGN KEY (produto_id) REFERENCES produtos(id)
);

-- Seções da LISTAGEM (ex: MERCEARIA, LANCHES, FRUTAS...)
CREATE TABLE secoes (
    id INTEGER PRIMARY KEY,
    nome VARCHAR(100) UNIQUE
);

-- Banca (da listagem oficial de 2025)
CREATE TABLE bancas (
    id INTEGER PRIMARY KEY,
    numero INT,
    feirante_id INTEGER,
    secao_id INT,
    feira_id INT,
    FOREIGN KEY (feirante_id) REFERENCES feirantes(id),
    FOREIGN KEY (secao_id) REFERENCES secoes(id),
    FOREIGN KEY (feira_id) REFERENCES feiras(id)
);
