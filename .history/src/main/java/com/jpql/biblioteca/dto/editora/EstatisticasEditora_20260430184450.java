package com.jpql.biblioteca.dto.editora;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EstatisticasEditora {

    private String nome;
    private Double quantidadeLivros;

    public EstatisticasEditora(String nome, Double quantidadeLivros) {
        this.nome = nome;
        this.quantidadeLivros = quantidadeLivros;
    }

    
}
