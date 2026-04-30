package com.jpql.biblioteca.dto;

import java.math.BigDecimal;

public record LivroMinimoProjection(

    String titulo,
    BigDecimal preco

) {
} 
