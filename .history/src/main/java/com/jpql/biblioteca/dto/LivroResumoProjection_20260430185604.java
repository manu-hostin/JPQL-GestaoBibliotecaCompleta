package com.jpql.biblioteca.dto;

import java.math.BigDecimal;

public interface LivroResumoProjection {

    String getTitulo();
    String getCategoria();
    BigDecimal getPreco();

}
