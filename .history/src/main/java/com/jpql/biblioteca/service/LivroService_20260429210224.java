package com.jpql.biblioteca.service;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.dto.livro.LivroResp;
import com.jpql.biblioteca.mapper.LivroMapper;
import com.jpql.biblioteca.model.Livro;
import com.jpql.biblioteca.repository.LivroRepo;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class LivroService {
    
    private LivroMapper mapper;
    private LivroRepo repo;

    public LivroResp cadastrarLivro (LivroReq req) {
        Livro livro = repo.save(mapper.paraEntidade(req, Editora editora, List<Autor> autores));

        
    }
}
