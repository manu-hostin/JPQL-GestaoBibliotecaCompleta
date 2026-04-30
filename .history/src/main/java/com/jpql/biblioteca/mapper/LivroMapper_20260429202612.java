package com.jpql.biblioteca.mapper;

import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.model.Autor;
import com.jpql.biblioteca.model.Editora;
import com.jpql.biblioteca.model.Livro;

public class LivroMapper {

    public Livro paraEntidade (LivroReq req){
        return new Livro (
            req.titulo(),
            req.isbn(),
            req.preco(),
            req.dataPublicacao(),
            req.categoria(),
            new Editora(req.editoraId()),
            req.autoresIds().stream().map(Autor::new).toList()
        );
    }
    
}
