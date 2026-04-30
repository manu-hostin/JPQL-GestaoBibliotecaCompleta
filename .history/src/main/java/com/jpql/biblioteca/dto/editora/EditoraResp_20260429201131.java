package com.jpql.biblioteca.dto.editora;

import java.util.List;

import com.jpql.biblioteca.model.Livro;

public record EditoraResp(

    Long id,
    String nome,
    List<Livro> livros

) {
    
}
