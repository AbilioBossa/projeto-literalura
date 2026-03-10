package com.literalura.literalura.dto;

public record DadosAutor(
        @JsonAlias("name")
        String nome,

        @JsonAlias("birth_year")
        Integer nascimento,

        @JsonAlias("death_year")
        Integer morte

) {}

