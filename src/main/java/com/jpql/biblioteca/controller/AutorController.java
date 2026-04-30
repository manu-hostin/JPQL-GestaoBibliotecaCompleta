package com.jpql.biblioteca.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jpql.biblioteca.dto.autor.AutorReq;
import com.jpql.biblioteca.dto.autor.AutorResp;
import com.jpql.biblioteca.service.AutorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {
    
    private final AutorService service;

    @PostMapping
    public ResponseEntity<AutorResp> cadastrarAutor (@Valid @RequestBody AutorReq req) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
            .body(service.cadastrarAutor(req));
    }
    
    @GetMapping("/{nome}")
    public ResponseEntity<List<AutorResp>> buscarAutorNome (@PathVariable String nome) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarPorNomeContaining(nome));
    }
}
