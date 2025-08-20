drop database if exists mercadinho;
create database if not exists mercadinho;
use mercadinho;

create table tb_produtos (
idProduto int not null auto_increment,
nomeProduto varchar(255) not null,
precoProduto double,
quantidadeProduto int,

constraint pk_idproduto primary key (idProduto)
);
	
create table tb_clientes (
idCliente int not null auto_increment,
nomeCliente varchar(255) not null,
cpfCliente varchar(15) not null,
sexoCliente varchar(1) not null,

constraint idCliente primary key (idCliente)
);

create table tb_vendas (
idVenda int not null auto_increment,
idProduto int not null,
idCliente int not null,
quantidadeVenda int not null,
precoVenda double not null,

constraint idVenda primary key (idVenda),
constraint idProduto foreign key (idProduto) references tb_produtos (idProduto),
constraint idCliente foreign key (idCliente) references tb_clientes (idCliente)
);


insert into tb_produtos (nomeProduto, precoProduto, quantidadeProduto) values 
('Arroz', 19.99, 100),
('Feijao', 29.99, 50),
('Batata', 9.99, 200),
('Carne', 15.50, 75),
('Suco de Laranja', 49.99, 30);

INSERT INTO tb_clientes (nomeCliente, cpfCliente, sexoCliente) VALUES 
('João Silva', '123.456.789-01', 'M'),
('Maria Oliveira', '234.567.890-12', 'F'),
('Carlos Souza', '345.678.90-123', 'M'),
('Ana Lima', '456.789.012-34', 'F'),
('Pedro Santos', '567.890.123-45', 'M');

INSERT INTO tb_vendas (idProduto, idCliente, quantidadeVenda, precoVenda) VALUES 
(1, 1, 5, 99.95),
(2, 1, 10, 299.99),
(3, 2, 8, 79.92),
(4, 3, 23, 356.5),
(5, 4, 10, 499.93),
(1, 5, 11, 219.89),
(2, 3, 7, 89.97),
(3, 5, 31, 309.69),
(4, 2, 15, 425.98),
(5, 1, 23, 103.95);

select p.nomeProduto as "Nome Produto", 
p.precoProduto as "Preço",
v.quantidadeVenda as "Quantidade",
c.nomeCliente as "Nome Comprador"
from tb_vendas v
inner join tb_clientes c on v.idCliente = c.idCliente
inner join tb_produtos p on v.idProduto = p.idProduto;

select p.nomeProduto, 
v.precoVenda,
v.quantidadeVenda ,
c.nomeCliente,
v.idVenda
from tb_vendas v
inner join tb_clientes c on v.idCliente = c.idCliente
inner join tb_produtos p on v.idProduto = p.idProduto;