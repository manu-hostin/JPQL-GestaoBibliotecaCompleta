package com.jpql.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EditoraRepo extends JpaRepository<Editora, Object> {
    
}
