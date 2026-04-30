package com.jpql.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.dto.autor.AutorReq;
import com.jpql.biblioteca.dto.autor.AutorResp;
import com.jpql.biblioteca.mapper.AutorMapper;
import com.jpql.biblioteca.model.Autor;
import com.jpql.biblioteca.repository.AutorRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorService {
    
    private final AutorMapper mapper;
    private final AutorRepo repo;
    
    public AutorResp cadastrarAutor (AutorReq req) {
        Autor autor = repo.save(mapper.paraEntidade(req));

        return mapper.paraResposta(autor);
    }

    public List<AutorResp> buscarPorNomeContaining (String nome) {
        List<Autor> autores = repo.findByNomeContainingIgnoreCase(nome);
    
        return autores.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    
}
