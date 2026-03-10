package com.literalura.literalura.dto;

public record DadosRespostas(
        @JsonAlias("results")
        List<DadosLivro> resultados

) {}

