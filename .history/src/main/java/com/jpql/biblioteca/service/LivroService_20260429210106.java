package com.jpql.biblioteca.service;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.mapper.LivroMapper;
import com.jpql.biblioteca.repository.LivroRepo;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Service
public class LivroService {
    
    private LivroMapper mapper;
    private LivroRepo repo;

    public 
}
