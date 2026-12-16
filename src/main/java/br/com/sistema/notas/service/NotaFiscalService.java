package br.com.sistema.notas.service;

import br.com.sistema.notas.dto.ItemNotaFiscalDTO;
import br.com.sistema.notas.dto.NotaFiscalDTO;
import br.com.sistema.notas.model.*;
import br.com.sistema.notas.repository.ClienteRepository;
import br.com.sistema.notas.repository.NotaFiscalRepository;
import br.com.sistema.notas.repository.ProdutoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NotaFiscalService {

    // Injetar
    private final NotaFiscalRepository notaFiscalRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    // Construtor
    public NotaFiscalService(NotaFiscalRepository notaFiscalRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository ) {
        this.notaFiscalRepository = notaFiscalRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // Implementar regra de negócio
    // Listar Notas
    public List<NotaFiscal> listarNotasFiscais() {
        return notaFiscalRepository.findAll(); // findall é extends JpaRepository
    }

    @Transactional
    public NotaFiscal cancelar(Long numero) {
        Optional<NotaFiscal> notaFiscalOptional = notaFiscalRepository.findByNumero(numero);

        if (notaFiscalOptional.isEmpty()) {
            throw new IllegalArgumentException("Nota fiscal não encontrada");
        }

        NotaFiscal nota = notaFiscalOptional.get();

        if (nota.getStatus() == StatusNota.CANCELADA) {
            throw new IllegalArgumentException("Nota fiscal já está cancelada");
        }

        nota.setStatus(StatusNota.CANCELADA);
        nota.setDataCancelamento(LocalDateTime.now());

        return notaFiscalRepository.save(nota);
    }

    // Passo a passo
    // 1. Verificar se o número da nota já existe
    // 2. Buscar o cliente pelo código
    // 3. Cria a nota vazia e preencher número data e cliente com setters

    public NotaFiscal buscarPorNumero(Long numero) {
        Optional<NotaFiscal> notaOptional = notaFiscalRepository.findByNumero(numero);

        if (notaOptional.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma nota físcal com esse número foi encontrada");
        }

        return notaOptional.get();
    }

    @Transactional // Garante que tudo aconteça numa única transação.
    public NotaFiscal emitir(NotaFiscalDTO dto) {
        if (notaFiscalRepository.existsByNumero(dto.numero())) {
            throw new IllegalArgumentException("Já existe uma Nota Fiscal com esse número");
        }

        // Busca cliente
        Optional<Cliente> clienteOptional = clienteRepository.findByCodigo(dto.codigoCliente());

        if (clienteOptional.isEmpty()) {
            throw new IllegalArgumentException("Essa nota não pertence a nenhum cliente");
        }

        Cliente cliente = clienteOptional.get(); // Cliente está salvo em cliente.

        NotaFiscal notaFiscal = new NotaFiscal();
        notaFiscal.setNumero(dto.numero());
        notaFiscal.setDataEmissao(dto.dataEmissao());
        notaFiscal.setCliente(cliente);

        // Busca o produto, calcual, númera e ligar à nota
        BigDecimal total = BigDecimal.ZERO;     // total = 0
        int sequencia = 1;                      // primeiro item será o 1
        for (ItemNotaFiscalDTO itemDto : dto.itens()) {

            // busca o produto do item
            Optional<Produto> produtoOptional = produtoRepository.findByCodigo(itemDto.codigoProduto());

            if (produtoOptional.isEmpty()) {
                throw new IllegalArgumentException("Produto não encontrado com código " + itemDto.codigoProduto());
            }

            Produto produto = produtoOptional.get(); // Retorna o produto

            // Calcular
            Integer qntItem = itemDto.quantidade();
            BigDecimal valorUnitario = produto.getValorUnitario();
            BigDecimal valorTotal = valorUnitario.multiply(BigDecimal.valueOf(qntItem));

            // Setters ItemNotaFiscal
            ItemNotaFiscal itemNotaFiscal = new ItemNotaFiscal();
            itemNotaFiscal.setNotaFiscal(notaFiscal);
            itemNotaFiscal.setSequencia(sequencia);
            itemNotaFiscal.setProduto(produto);
            itemNotaFiscal.setQuantidade(qntItem);
            itemNotaFiscal.setValorTotal(valorTotal);
            itemNotaFiscal.setValorUnitario(valorUnitario);

            notaFiscal.getItens().add(itemNotaFiscal);

            total = total.add(valorTotal);
            sequencia++;
        }

        notaFiscal.setTotalNota(total);
        return notaFiscalRepository.save(notaFiscal);
    }
}
