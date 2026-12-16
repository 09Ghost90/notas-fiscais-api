package br.com.sistema.notas.service;

import br.com.sistema.notas.dto.ProdutoDTO;
import br.com.sistema.notas.dto.ProdutoUpdateDTO;
import br.com.sistema.notas.model.Produto;
import br.com.sistema.notas.repository.ItemNotaFiscalRepository;
import br.com.sistema.notas.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    // Injection
    private final ProdutoRepository produtoRepository;
    private final ItemNotaFiscalRepository itemNotaFiscalRepository;


    // Construtor
    public ProdutoService(ProdutoRepository produtoRepository, ItemNotaFiscalRepository itemNotaFiscalRepository) {
        this.produtoRepository = produtoRepository;
        this.itemNotaFiscalRepository = itemNotaFiscalRepository;
    }

    // Implementação da regra de negócio
    // Listar Produtos
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorCodigo(Long codigo) {
        Optional<Produto> produtoOptional = produtoRepository.findByCodigo(codigo);

        if (produtoOptional.isEmpty()) {
            throw new IllegalArgumentException("Produto não encontrado");
        }

        Produto produto = produtoOptional.get();
        return produto;
    }

    // Adicionar Produto
    public Produto cadastrar(ProdutoDTO dto) {
        if (produtoRepository.existsByCodigo(dto.codigo())) {
            throw new IllegalArgumentException("Já existe um produto com esse código");
        }

        Produto novoProduto = new Produto(
                dto.codigo(),
                dto.descricao(),
                dto.valorUnitario()
        );

        return produtoRepository.save(novoProduto);
    }

    // Atualizar Produto
    public Produto atualizar(Long codigo, ProdutoUpdateDTO dto) {

        // Verificar se o Produto existe
        Optional<Produto> produtoOptional = produtoRepository.findByCodigo(codigo);

        if (produtoOptional.isEmpty()) {
            throw new IllegalArgumentException("Produto não encontrado");
        }

        // Atualizando...
        Produto produto = produtoOptional.get();

        if (dto.descricao() != null) {
            produto.setDescricao(dto.descricao());
        }

        if (dto.valorUnitario() != null) {
            produto.setValorUnitario(dto.valorUnitario());
        }

        return produtoRepository.save(produto);
    }

    // Deletar Produto
    public void deletar(Long codigo) {
        Optional<Produto> produtoOptional = produtoRepository.findByCodigo(codigo);

        if (produtoOptional.isEmpty()) {
            throw new IllegalArgumentException("Produto não encontrado");
        }

        // Verificar se existe item relacionado
        if (itemNotaFiscalRepository.existsByProdutoCodigo(codigo)) {
            throw new IllegalArgumentException("Produto está em notas fiscais e não pode ser excluído");
        }

        Produto produto = produtoOptional.get();

        produtoRepository.delete(produto);
    }
}

