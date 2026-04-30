package com.jpql.biblioteca.mapper;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.editora.EditoraReq;
import com.jpql.biblioteca.model.Editora;

@Component
public class EditoraMapper {

    public Editora paraEntidade (EditoraReq req) {
        return new Editora(
            req.nome(),
            req.livros()
        )
    }
    
}
