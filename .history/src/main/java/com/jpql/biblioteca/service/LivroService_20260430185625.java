package com.jpql.biblioteca.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jpql.biblioteca.dto.LivroAutorProjection;
import com.jpql.biblioteca.dto.LivroMinimoProjection;
import com.jpql.biblioteca.dto.LivroResumoProjection;
import com.jpql.biblioteca.dto.LivroTituloProjection;
import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.dto.livro.LivroResp;
import com.jpql.biblioteca.mapper.LivroMapper;
import com.jpql.biblioteca.model.Autor;
import com.jpql.biblioteca.model.Editora;
import com.jpql.biblioteca.model.Livro;
import com.jpql.biblioteca.repository.AutorRepo;
import com.jpql.biblioteca.repository.EditoraRepo;
import com.jpql.biblioteca.repository.LivroRepo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class LivroService {
    
    private final LivroMapper mapper;
    private final LivroRepo repo;
    private final EditoraRepo editoraRepo;
    private final AutorRepo autorRepo;

    public LivroResp cadastrarLivro (LivroReq req) {

        Editora editora = editoraRepo.findById(req.editoraId())
            .orElseThrow(() -> new RuntimeException("Editora não encontrada."));

        List<Autor> lista = autorRepo.findAllById(req.autoresIds());

        Livro livro = repo.save(mapper.paraEntidade(req, editora, lista));

        return mapper.paraResposta(livro);
    }

    public LivroResp buscarPorTitulo (String titulo) {
        Livro livro = repo.findByTitulo(titulo)
            .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        return mapper.paraResposta(livro);
    }

    public List<LivroResp> buscarPorCategoriaEPreco (String categoria, BigDecimal preco) {
        List<Livro> livros = repo.buscarLivroCategoriaPreco(categoria, preco);
        
        return livros.stream()          // pega a lista
            .map(mapper::paraResposta)  // passa para resposta
            .toList();                  // cria uma nova lista

    }

    public List<LivroResp> buscarEntrePrecos (BigDecimal preco1, BigDecimal preco2) {
        List<Livro> livros = repo.buscarBetweenPrecos(preco1, preco2);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> buscarPorCategorias (List<String> listaCategorias) {
        List<Livro> livros = repo.buscarPorCategorias(listaCategorias);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> buscarISBNNulo () {
        List<Livro> livrosNulos = repo.buscarISBNNulo();

        return livrosNulos.stream()
            .map(mapper::paraResposta)
            .toList();
    }
    
    public List<LivroResp> ordenarPorTituloEditora (String editora) {
        List<Livro> livros = repo.ordenarPorTituloDaEditora(editora);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public Long buscarLivroPorNacionalidadeAutor (String nacionalidade) {
        return repo.buscarPorNacionalidadeAutor(nacionalidade);
    }

    public List<String> buscarTituloPorCategoria (String categoria) {
       return repo.buscarTituloPorCategoria(categoria);
    }

    public List<LivroResp> buscarLivrosPorNomeAutor (String nome) {
        List<Livro> livros = repo.buscarLivroPorNomeAutor(nome);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> buscarLivrosPorNomeAutorCompleto (String nome) {
        List<Livro> livros = repo.buscarLivroPorNomeAutorCompleto(nome);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public Double mediaPrecoPorNomeEditora (String nome) {
        return repo.mediaDePrecosPorNomeEditora(nome);
    }

    public List<LivroResp> buscarLivrosPrecoAcimaMedia () {
        List<Livro> livros = repo.buscarLivrosComPrecoAcimaMedia();

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> buscarLivrosDe2023 () {
        List<Livro> livros = repo.livrosDe2023();

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> livrosAutoresBrasileiros () {
        List<Livro> livros = repo.livrosDeAutoresBrasileiros();

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroResp> buscarPorCategoriaLOWER (String cat) {
        List<Livro> livros = repo.buscarPorCategoriaLOWER(cat);

        return livros.stream()
            .map(mapper::paraResposta)
            .toList();
    }

    public List<LivroMinimoProjection> testeLivroMinimoProjections () {
        return repo.testeLivroMinimoProjections();
    }

    public List<LivroAutorProjection> buscarLivrosPorNacionalidade(String nac) {
        return repo.buscarLivrosAutoresPorNacionalidade(nac);
    }

    public List<LivroTituloProjection> buscarTitulos(String categoria) {
        return repo.findByCategoria(categoria, LivroTituloProjection.class);
    }

    public List<LivroResumoProjection> buscarResumo(String categoria) {
        return repo.findByCategoria(categoria, LivroResumoProjection.class);
    }
}