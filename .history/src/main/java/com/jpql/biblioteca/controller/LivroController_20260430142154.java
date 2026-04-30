package com.jpql.biblioteca.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jpql.biblioteca.service.LivroService;

@RestController
@RequestMapping("/livros")
public class LivroController {
    
    private final LivroService service;

    
}
