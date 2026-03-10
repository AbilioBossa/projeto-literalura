PROJETO LITERALURA
Projeto desenvolvido em Java utilizando menu interativo no terminal para buscar livros da API pública Gutendex (Project Gutenberg), armazenando autores e livros em um banco de dados PostgreSQL.

Este projeto segue a proposta do desafio final do curso da Alura, utilizando boas práticas de organização de código, consumo de API externa e persistência de dados com JPA.
Este projeto segue a proposta do desafio final do curso da Alura, utilizando boas práticas de organização de código, consumo de API externa e persistência de dados com JPA.

Tecnologias utilizadas

Java 17+

Spring Boot

Spring Data JPA

PostgreSQL

Jackson (mapeamento JSON)

Estrutura do Projeto
catalogo-livros
│
├── principal
│   └── Principal.java
│
├── model
│   ├── Autor.java
│   └── Livro.java
│
├── repository
│   ├── AutorRepository.java
│   └── LivroRepository.java
│
├── dto
│   ├── DadosResposta.java
│   ├── DadosLivro.java
│   └── DadosAutor.java
│
├── service
│   ├── ConsumoAPI.java
│   └── ConverteDados.java
│
└── CatalogoLivrosApplication.java
API Gutendex (Project Gutenberg)

Maven
