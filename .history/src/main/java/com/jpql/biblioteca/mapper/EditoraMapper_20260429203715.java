package com.jpql.biblioteca.mapper;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.editora.EditoraReq;
import com.jpql.biblioteca.dto.editora.EditoraResp;
import com.jpql.biblioteca.model.Editora;

@Component
public class EditoraMapper {

    public Editora paraEntidade (EditoraReq req) {
        Editora editora = new Editora();

        editora.setNome(req.nome());
        editora.setLivros(req.livros());

        return editora;
    }
    
    public EditoraResp paraResp (Editora editora) {
        return new EditoraResp(
            editora.getId(),
            editora.getNome(),
            editora.getLivros(),
            editora.get
        )
    }
}
