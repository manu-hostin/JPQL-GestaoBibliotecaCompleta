package com.jpql.biblioteca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import com.jpql.biblioteca.dto.editora.EstatisticasEditora;
import com.jpql.biblioteca.service.EditoraService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EditoraController {
    
    private final EditoraService service;

    @GetMapping("/estatisticas/editora")
    public ResponseEntity<List<EstatisticasEditora>> buscarEstatisticasEditora() {
        return ResponseEntity.ok(service.buscarEstatisticasEditora());
    }

}
