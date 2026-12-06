USE oficina_db;


INSERT INTO cliente (nome, telefone) VALUES
('João Silva', '47999999999'),
('Maria Souza', '47988888888');

INSERT INTO veiculo (id_cliente, placa, modelo, ano) VALUES
(1, 'ABC1D23', 'Fiat Argo 1.3', 2018),
(2, 'DEF4G56', 'Chevrolet Onix', 2022);
