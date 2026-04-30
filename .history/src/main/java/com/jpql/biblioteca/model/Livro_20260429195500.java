package com.jpql.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name="livro")
@Getter
@Setter
public class Livro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    
}
