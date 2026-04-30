package com.jpql.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpql.biblioteca.model.Livro;

public interface LivroRepo extends JpaRepository<Livro, Long>{
    
}
