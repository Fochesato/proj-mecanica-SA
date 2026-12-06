CREATE DATABASE IF NOT EXISTS oficina_db;

USE oficina_db;


CREATE TABLE IF NOT EXISTS cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(11) NOT NULL
);


CREATE TABLE IF NOT EXISTS veiculo (
    id_veiculo INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    placa VARCHAR(7) NOT NULL UNIQUE,
    modelo VARCHAR(100) NOT NULL,
    ano INT NOT NULL,

    FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);


CREATE TABLE IF NOT EXISTS servico (
    id_servico INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    preco_mao_obra DECIMAL(10,2) NOT NULL,

    CHECK (preco_mao_obra >= 0)
);

CREATE TABLE IF NOT EXISTS ordem_servico (
    id_ordem_servico INT AUTO_INCREMENT PRIMARY KEY,
    id_veiculo INT NOT NULL,
    id_servico INT NOT NULL,
    data_abertura DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_fechamento DATETIME,
    status ENUM(
        'ABERTA',
        'EM_EXECUCAO',
        'SUSPENSA',
        'FINALIZADA'
    ) DEFAULT 'ABERTA',

    FOREIGN KEY (id_veiculo)
        REFERENCES veiculo(id_veiculo),

    FOREIGN KEY (id_servico)
        REFERENCES servico(id_servico)
);

