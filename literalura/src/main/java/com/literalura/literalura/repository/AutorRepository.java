package com.literalura.literalura.repository;

public interface AutorRepository {
    public interface AutorRepository extends JpaRepository<Autor,Long>{

        Optional<Autor> findByNome(String nome);

    }
}
