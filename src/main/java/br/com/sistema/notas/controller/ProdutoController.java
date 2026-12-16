package br.com.sistema.notas.controller;

import br.com.sistema.notas.dto.ProdutoDTO;
import br.com.sistema.notas.dto.ProdutoUpdateDTO;
import br.com.sistema.notas.model.Produto;
import br.com.sistema.notas.service.ProdutoService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    // Injection
    private final ProdutoService produtoService;

    // Construtor
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    //GET p/ Listar
    @GetMapping
    public List<Produto> listar() {
        return produtoService.listarProdutos();
    }

    //GET p/ buscar um Produto
    @GetMapping("/{codigo}")
    public ResponseEntity<Produto> buscarPorCodigo(@PathVariable Long codigo) {
        Produto produto = produtoService.buscarPorCodigo(codigo);
        return ResponseEntity.status(HttpStatus.OK).body(produto);
    }

    //Post p/ Criar
    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody @Valid ProdutoDTO dto) {
        Produto produtoSalvo = produtoService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    // Atualizar
    @PatchMapping("/{codigo}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long codigo, @RequestBody ProdutoUpdateDTO dto) {
        Produto produtoAtualizado = produtoService.atualizar(codigo, dto);
        return ResponseEntity.status(HttpStatus.OK).body(produtoAtualizado);
    }

    // Deletar
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable Long codigo) {

        produtoService.deletar(codigo);

        return ResponseEntity.noContent().build();

    }
}
