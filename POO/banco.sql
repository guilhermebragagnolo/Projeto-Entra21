CREATE DATABASE BD_aula;

USE BD_aula;

CREATE TABLE tb_clientes(

    id INT AUTO_INCREMENT PRIMARY KEY,
    cpf VARCHAR(14) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    rua VARCHAR(100),
    numero INT,
    bairro VARCHAR(100),
    cep VARCHAR(10),
    cidade VARCHAR(100),
    estado VARCHAR(2)

);

CREATE TABLE tb_produtos(

    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(100) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    estoque INT NOT NULL

);

CREATE TABLE pedido(

    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT NOT NULL,
    data DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_pedido_cliente
    FOREIGN KEY(cliente_id)
    REFERENCES tb_clientes(id)

);

CREATE TABLE pedido_produto(

    pedido_id INT NOT NULL,
    produto_id INT NOT NULL,
    quantidade INT NOT NULL,

    CONSTRAINT fk_pp_pedido
    FOREIGN KEY(pedido_id)
    REFERENCES pedido(id),

    CONSTRAINT fk_pp_produto
    FOREIGN KEY(produto_id)
    REFERENCES tb_produtos(id)

);