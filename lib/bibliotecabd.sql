CREATE DATABASE bibliotecabd;
USE bibliotecaBD;


 create table livros (
    id int primary key auto_increment,
    titulo varchar(255) not null,
    autor varchar(255) not null,
    ano_publicacao int not null,
    genero varchar(100) not null
);

insert into livros (titulo, autor, ano_publicacao, genero) values
('O Senhor dos Anéis', 'J.R.R. Tolkien', 1954, 'Fantasia'),
('1984', 'George Orwell', 1949, 'Distopia'),
('Dom Quixote', 'Miguel de Cervantes', 1605, 'Romance'),
('A Guerra dos Tronos', 'George R.R. Martin', 1996, 'Fantasia'),
('O Pequeno Príncipe', 'Antoine de Saint-Exupéry', 1943, 'Fábula');

select * from livros;

 create table usuarios (
    id int primary key auto_increment,
    nome varchar(255) not null,
    email varchar(255) not null unique,
    senha varchar(255) not null
);
insert into usuarios (nome, email, senha) values
('Alice', 'alice@email.com', 'senha123'),
('Bob', 'bob@email.com', 'senha456'),
('Charlie', 'charlie@email.com', 'senha789');

select * from usuarios;

    create table emprestimos (
        id int primary key auto_increment,
        livro_id int not null,
        usuario_id int not null,
        data_emprestimo date not null,
        data_devolucao date,
        foreign key (livro_id) references livros(id),
        foreign key (usuario_id) references usuarios(id)
    );
insert into emprestimos (livro_id, usuario_id, data_emprestimo) values
(1, 1, '2024-01-15'),
(2, 2, '2024-01-20'),
(3, 3, '2024-01-25');       
select * from emprestimos;

