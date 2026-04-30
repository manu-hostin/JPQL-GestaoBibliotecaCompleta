package com.jpql.biblioteca.mapper;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.model.Autor;
import com.jpql.biblioteca.model.Editora;
import com.jpql.biblioteca.model.Livro;

@Component
public class LivroMapper {

    public Livro paraEntidade (LivroReq req){
        Livro livro = new Livro();
        
        livro.setTitulo(req.titulo());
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
