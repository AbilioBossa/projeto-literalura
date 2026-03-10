package com.literalura.literalura.repository;

public interface LivroRepository {
    public interface LivroRepository extends JpaRepository<Livro,Long>{

        List<Livro> findByIdioma(String idioma);
}
