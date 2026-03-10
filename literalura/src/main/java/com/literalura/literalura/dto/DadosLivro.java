package com.literalura.literalura.dto;

public record DadosLivro(
        @JsonAlias("title")
        String titulo,

        @JsonAlias("languages")
        List<String> idiomas,

        @JsonAlias("download_count")
        Integer downloads,

        @JsonAlias("authors")
        List<DadosAutor> autores

) {}

