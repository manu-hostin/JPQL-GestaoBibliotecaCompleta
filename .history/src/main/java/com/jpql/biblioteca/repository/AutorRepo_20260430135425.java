package com.jpql.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jpql.biblioteca.model.Autor;

@Repository
public interface AutorRepo extends JpaRepository<Autor, Long> {

        List<Autor> findByNomeContainingIgnoreCase (String nome);    

    
}
