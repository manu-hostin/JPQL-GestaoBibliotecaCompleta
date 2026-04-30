package com.jpql.biblioteca.service;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.mapper.AutorMapper;
import com.jpql.biblioteca.repository.AutorRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorService {
    
    private AutorMapper mapper;
    private AutorRepo repo;
    
}
