package com.jpql.biblioteca.dto.livro;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LivroReq(

     String titulo;
    String isbn;
    igDecimal preco;
    private LocalDate dataPublicacao;
    private String categoria;
) {
    
}
