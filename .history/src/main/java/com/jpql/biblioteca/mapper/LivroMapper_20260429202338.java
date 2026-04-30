package com.jpql.biblioteca.mapper;

import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.model.Livro;

public class LivroMapper {

    public Livro paraEntidade (LivroReq req){
        return new LivroReq (
            req.titulo(),
            req.isbn(),
            req.preco(),
            req.dataPublicacao(),
            req.categoria(),
            req.editoraId(),
            req.autoresIds()
        );
    }
    
}
