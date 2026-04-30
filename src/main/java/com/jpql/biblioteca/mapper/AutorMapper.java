package com.jpql.biblioteca.mapper;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.autor.AutorReq;
import com.jpql.biblioteca.dto.autor.AutorResp;
import com.jpql.biblioteca.model.Autor;

@Component
public class AutorMapper {
    
    public Autor paraEntidade (AutorReq req) {
        Autor autor = new Autor();

        autor.setNome(req.nome());
        autor.setNacionalidade(req.nacionalidade());

        return autor;
    }

     public static AutorResp paraResposta (Autor autor) {
        return new AutorResp(
            autor.getId(),
            autor.getNome(),
            autor.getNacionalidade()
        );
    }
}
