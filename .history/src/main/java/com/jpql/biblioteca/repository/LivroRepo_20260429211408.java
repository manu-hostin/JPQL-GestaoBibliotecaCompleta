package com.jpql.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jpql.biblioteca.dto.livro.LivroResp;
import com.jpql.biblioteca.model.Livro;

@Repository
public interface LivroRepo extends JpaRepository<Livro, Long>{

    Optional<Livro> findByTitulo (String titulo); 
    
}
