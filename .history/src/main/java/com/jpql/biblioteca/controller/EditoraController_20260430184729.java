package com.jpql.biblioteca.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public class EditoraController {
    
    @GetMapping("/estatisticas/editora")
    public ResponseEntity<List<EstatisticasEditoraDTO>> buscarEstatisticasEditora() {
        return ResponseEntity.ok(service.buscarEstatisticasEditora());
    }

}
