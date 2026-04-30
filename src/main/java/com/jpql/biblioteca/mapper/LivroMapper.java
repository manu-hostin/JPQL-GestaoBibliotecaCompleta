package com.jpql.biblioteca.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.dto.livro.LivroResp;
import com.jpql.biblioteca.model.Autor;
import com.jpql.biblioteca.model.Editora;
import com.jpql.biblioteca.model.Livro;

@Component
public class LivroMapper {

    public Livro paraEntidade (LivroReq req, Editora editora, List<Autor> autores){
        Livro livro = new Livro();
        
        livro.setTitulo(req.titulo());
        livro.setIsbn(req.isbn());
        livro.setPreco(req.preco());
        livro.setDataPublicacao(req.dataPublicacao());
        livro.setCategoria(req.categoria());

        livro.setEditora(editora);
        livro.setAutores(autores);

        return livro;
    }
    
    public LivroResp paraResposta (Livro livro) {
        return new LivroResp(
            livro.getId(),
            livro.getTitulo(),
            livro.getIsbn(),
            livro.getPreco(),
            livro.getDataPublicacao(),
            livro.getCategoria(),
            livro.getEditora().getId(),
            livro.getEditora().getNome(),
            livro.getAutores()
        );
    }

}
