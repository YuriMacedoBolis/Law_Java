create database aula_16;
use aula_16;

create table tb_parte(
id_parte int not null auto_increment primary key,
cpf_parte varchar(11),
nome_parte varchar(25),
tipo_parte tinyint
);

create table tb_processo_parte(
id_processo_parte int not null primary key auto_increment,
id_parte int,
id_processo int,
foreign key(id_parte) references tb_parte(id_parte),
foreign key(id_processo) references tb_processo(id_processo)
);

create table tb_especie(
id_especie int not null primary key auto_increment,
descricao_especie varchar(100)
);

create table tb_processo(
id_processo int not null auto_increment primary key,
numero_processo varchar(25),
id_especie int not null,
vara_processo varchar(100),
foreign key(id_especie) references tb_especie(id_especie)
);

insert into tb_especie(descricao_especie)values
("Mandado de Segurança");

select * from tb_processo;
select * from tb_parte;
select * from tb_processo_parte;
