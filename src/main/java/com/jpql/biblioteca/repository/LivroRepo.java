package com.jpql.biblioteca.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jpql.biblioteca.dto.LivroAutorProjection;
import com.jpql.biblioteca.dto.LivroMinimoProjection;
import com.jpql.biblioteca.model.Livro;

@Repository
public interface LivroRepo extends JpaRepository<Livro, Long>{

        Optional<Livro> findByTitulo (String titulo); 
        <T> List<T> findByCategoria(String categoria, Class<T> type);
        
        @Query("""
                SELECT l 
                FROM Livro l
                WHERE l.categoria = :cat
                AND l.preco < :preco
                """)
        List<Livro> buscarLivroCategoriaPreco (@Param("cat") String categoria,
                                                @Param("preco") BigDecimal preco);

        @Query("""
                SELECT l
                FROM Livro l
                WHERE l.preco BETWEEN :precoUm AND :precoDois
                """)
        List<Livro> buscarBetweenPrecos (@Param("precoUm") BigDecimal precoUm,
                                    @Param("precoDois") BigDecimal precoDois);
    
        @Query("""
                SELECT l
                FROM Livro l
                WHERE l.categoria IN :categoriasLista
                """)
        List<Livro> buscarPorCategorias (@Param("categoriasLista") List<String> categorias);

        @Query("""
                SELECT l
                FROM Livro l
                WHERE l.isbn is null
                """)
        List<Livro> buscarISBNNulo ();

        @Query("""
                SELECT l
                FROM Livro l
                WHERE l.editora.nome = :editora
                ORDER BY l.titulo ASC
                """)
        List<Livro> ordenarPorTituloDaEditora (@Param("editora") String editora);

        @Query("""
                SELECT COUNT(l)
                FROM Livro l
                JOIN l.autores a
                WHERE a.nacionalidade = :nac 
                """)
        Long buscarPorNacionalidadeAutor (@Param("nac") String nac);

        @Query("""
                SELECT l.titulo
                FROM Livro l
                WHERE l.categoria = :cat
                """)
        List<String> buscarTituloPorCategoria (@Param("cat") String categoria);

        @Query("""
                SELECT l
                FROM Livro l
                JOIN l.autores a
                WHERE a.nome = :nome
                """)
        List<Livro> buscarLivroPorNomeAutor (@Param("nome") String nome);

        @Query("""
                SELECT l
                FROM Livro l
                JOIN FETCH l.autores a
                WHERE a.nome = :nome
                """)
        List<Livro> buscarLivroPorNomeAutorCompleto (@Param("nome") String nome);

        @Query("""
                SELECT AVG(l.preco)
                FROM Livro l
                WHERE l.editora.nome = :nome
                """)
        Double mediaDePrecosPorNomeEditora (@Param("nome") String nome);

        @Query("""
                SELECT l
                FROM Livro l
                WHERE l.preco > (
                        SELECT AVG(l2.preco)
                        FROM Livro l2
                )
                """)
        List<Livro> buscarLivrosComPrecoAcimaMedia ();

        @Query("""
                SELECT l
                FROM Livro l
                WHERE dataPublicacao = 2023
                """)
        public List<Livro> livrosDe2023 ();

        @Query(value = """
                SELECT l.*
                FROM Livro l
                JOIN livro_autores la ON l.id = la.livro_id
                JOIN autor a ON a.id = la.autores_id
                WHERE a.nacionalidade = 'Brasileiro'
                """, nativeQuery=true)
        public List<Livro> livrosDeAutoresBrasileiros ();

        @Query(value = """
                SELECT l.*
                FROM Livro l
                WHERE LOWER(categoria) = LOWER(:cat)
                """, nativeQuery=true)
        public List<Livro> buscarPorCategoriaLOWER (@Param("cat") String cat);

        @Query("""
                SELECT l.titulo,
                        l.preco
                FROM Livro
                """)
        public List<LivroMinimoProjection> testeLivroMinimoProjections ();

        @Query(value = """
                SELECT 
                        l.titulo AS titulo,
                        a.nome AS nomeAutor
                FROM livro l
                JOIN livro_autores la ON l.id = la.livro_id
                JOIN autor a ON a.id = la.autores_id
                WHERE LOWER(a.nacionalidade) = LOWER(:nac)
                """, nativeQuery = true)
        List<LivroAutorProjection> buscarLivrosAutoresPorNacionalidade(@Param("nac") String nac);


}
