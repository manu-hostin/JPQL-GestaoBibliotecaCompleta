package com.jpql.biblioteca.dto.editora;

import java.util.List;

import com.jpql.biblioteca.model.Livro;

public record EditoraReq(

    String nome, 
    List<Livro> livros

) {}
