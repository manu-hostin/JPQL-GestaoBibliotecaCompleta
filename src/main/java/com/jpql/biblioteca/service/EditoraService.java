package com.jpql.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.dto.editora.EditoraReq;
import com.jpql.biblioteca.dto.editora.EditoraResp;
import com.jpql.biblioteca.dto.editora.EstatisticasEditora;
import com.jpql.biblioteca.mapper.EditoraMapper;
import com.jpql.biblioteca.model.Editora;
import com.jpql.biblioteca.repository.EditoraRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EditoraService {

    private EditoraMapper mapper;
    private EditoraRepo repo;

    public EditoraResp cadastrarEditora (EditoraReq editoraReq) {
        Editora editora = repo.save(mapper.paraEntidade(editoraReq));

        return mapper.paraResp(editora);
    }

    public List<EstatisticasEditora> buscarEstatisticasEditora() {
        return repo.buscarEstatisticasPorEditora();
    }
    
}
