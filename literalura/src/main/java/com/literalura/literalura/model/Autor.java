package com.literalura.literalura.model;

public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer nascimento;
    private Integer morte;

    public Autor(){}

    public Autor(String nome, Integer nascimento, Integer morte){
        this.nome = nome;
        this.nascimento = nascimento;
        this.morte = morte;
    }

    public boolean vivoNoAno(int ano){
        return nascimento <= ano && (morte == null || morte >= ano);
    }

    // getters e setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getNascimento() {
        return nascimento;
    }

    public void setNascimento(Integer nascimento) {
        this.nascimento = nascimento;
    }

    public Integer getMorte() {
        return morte;
    }

    public void setMorte(Integer morte) {
        this.morte = morte;
    }
}

