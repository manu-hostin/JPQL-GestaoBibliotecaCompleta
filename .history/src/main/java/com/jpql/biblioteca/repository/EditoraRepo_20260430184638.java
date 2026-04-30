package com.jpql.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jpql.biblioteca.dto.editora.EstatisticasEditora;
import com.jpql.biblioteca.model.Editora;

@Repository
public interface EditoraRepo extends JpaRepository<Editora, Long> {

    @Query("""
            SELECT new EstatisticasEditora(
                e.nome,
                COUNT(l)
            )
            FROM Livro l
            JOIN l.editora e
            GROUP BY e.nome
            """)
    List<EstatisticasEditora> buscarEstatisticasPorEditora();
    
}
