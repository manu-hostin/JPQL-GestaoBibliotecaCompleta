package com.jpql.biblioteca.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jpql.biblioteca.dto.LivroAutorProjection;
import com.jpql.biblioteca.dto.LivroMinimoProjection;
import com.jpql.biblioteca.dto.LivroResumoProjection;
import com.jpql.biblioteca.dto.LivroTituloProjection;
import com.jpql.biblioteca.dto.livro.LivroReq;
import com.jpql.biblioteca.dto.livro.LivroResp;
import com.jpql.biblioteca.service.LivroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController {
    
    private final LivroService service;

    @PostMapping
    public ResponseEntity<LivroResp> cadastrarLivro (@Valid @RequestBody LivroReq req) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
            .body(service.cadastrarLivro(req));
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<LivroResp> buscarPorTitulo (@PathVariable String titulo) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarPorTitulo(titulo));
    }

    @GetMapping("/categoria/{categoria}/preco/{preco}")
    public ResponseEntity<List<LivroResp>> buscarPorCategoriaPreco (@PathVariable String categoria,
                                                                    @PathVariable BigDecimal preco) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarPorCategoriaEPreco(categoria, preco));
    }

    @GetMapping("/preco/{preco1}/{preco2}")
    public ResponseEntity<List<LivroResp>> buscarEntrePrecos (@PathVariable BigDecimal preco1, @PathVariable BigDecimal preco2){
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarEntrePrecos(preco1, preco2));
    }

    @GetMapping("/categorias")
    public ResponseEntity<List<LivroResp>> buscarPorCategorias (@RequestParam List<String> categorias) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarPorCategorias(categorias));
    }    

    @GetMapping("/isbn/nulos")
    public ResponseEntity<List<LivroResp>> buscarPorISBNNulos () {
        List<LivroResp> lista = service.buscarISBNNulo();

        if(lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/ordenar/{editora}")
    public ResponseEntity<List<LivroResp>> ordenarPorTitulo (@PathVariable String editora) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.ordenarPorTituloEditora(editora));
    }

    @GetMapping("/autor/{nacionalidade}")
    public ResponseEntity<Long> contarPorNacionalidadeAutor (@PathVariable String nacionalidade) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarLivroPorNacionalidadeAutor(nacionalidade));
    }

    // NÍVEL 2 - Não testei ainda:
    @GetMapping("/categoria/{categoria}") // certo
    public ResponseEntity<List<String>> buscarTituloPorCategoria (@PathVariable String categoria) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarTituloPorCategoria(categoria));
    }

    @GetMapping("/autor/buscar/{nome}") // certo
    public ResponseEntity<List<LivroResp>> buscarLivrosPorNomeAutor (@PathVariable String nome) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarLivrosPorNomeAutor(nome));
    }

    @GetMapping("/autorCompleto/{nome}") // certo
    public ResponseEntity<List<LivroResp>> buscarLivrosPorNomeAutorCompleto (@PathVariable String nome) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarLivrosPorNomeAutorCompleto(nome));
    }

    @GetMapping("/precos/{nome}") // certo
    public ResponseEntity<Double> mediaPrecoPorNomeEditora (@PathVariable String nome) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.mediaPrecoPorNomeEditora(nome));
    }

    @GetMapping("/media/alta") // certo
    public ResponseEntity<List<LivroResp>> livrosAcimaMedia () {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarLivrosPrecoAcimaMedia());
    }

    // NÍVEL 3
    @GetMapping("/ano/2023") 
    public ResponseEntity<List<LivroResp>> livrosDe2023 () {
        return ResponseEntity.status(HttpStatus.OK)
        .body(service.buscarLivrosDe2023());
    }

    @GetMapping("/autoresBrasileiros")
    public ResponseEntity<List<LivroResp>> livrosAutoresBrasileiros () {
        return ResponseEntity.status(HttpStatus.OK)
        .body(service.livrosAutoresBrasileiros());
    }

    @GetMapping("/categoria/lower/{categoria}")
    public ResponseEntity<List<LivroResp>> buscarPorCategoriaLOWER (@PathVariable String categoria) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.buscarPorCategoriaLOWER(categoria));
    }

    // NÍVEL 4
    @GetMapping("/livroMinimo/{titulo}")
    public ResponseEntity<List<LivroMinimoProjection>> testeLivroMinimoProjection () {
        return ResponseEntity.status(HttpStatus.OK)
            .body(service.testeLivroMinimoProjections());
    }

    @GetMapping("/nativo/autores/{nacionalidade}")
    public ResponseEntity<List<LivroAutorProjection>> buscarNativo(@PathVariable String nacionalidade) {
        return ResponseEntity.ok(service.buscarLivrosPorNacionalidade(nacionalidade));
    }

    @GetMapping("/proj/titulo/{categoria}")
    public ResponseEntity<List<LivroTituloProjection>> buscarTitulos(@PathVariable String categoria) {
        return ResponseEntity.ok(service.buscarTitulos(categoria));
    }

    @GetMapping("/proj/resumo/{categoria}")
    public ResponseEntity<List<LivroResumoProjection>> buscarResumo(@PathVariable String categoria) {
        return ResponseEntity.ok(service.buscarResumo(categoria));
    }

}
