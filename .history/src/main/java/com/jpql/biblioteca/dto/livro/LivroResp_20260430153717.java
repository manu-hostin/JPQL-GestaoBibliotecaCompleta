package com.jpql.biblioteca.dto.livro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.jpql.biblioteca.model.Autor;

public record LivroResp(

    Long id,
    String titulo,
    String isbn,
    BigDecimal preco,
    LocalDate dataPublicacao,
    String categoria,
    Long editoraId,
    String nomeEditora,          // Apenas o ID para vincular
    List<Autor> autoresIds

) {}
