package com.jpql.biblioteca.dto.livro;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LivroReq(

    String titulo,
    String isbn,
    BigDecimal preco,
    LocalDate dataPublicacao,
    String categoria,
    Long editoraId,          // Apenas o ID para vincular
    List<Long> autoresIds
) {}
