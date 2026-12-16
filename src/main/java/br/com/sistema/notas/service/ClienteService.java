package br.com.sistema.notas.service;

import br.com.sistema.notas.dto.ClienteDTO;
import br.com.sistema.notas.dto.ClienteUpdateDTO;
import br.com.sistema.notas.model.Cliente;
import br.com.sistema.notas.repository.ClienteRepository;
import br.com.sistema.notas.repository.NotaFiscalRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

@Service
public class ClienteService {

    // Injection
    private final ClienteRepository clienteRepository;
    private final NotaFiscalRepository notaFiscalRepository;

    // Construtor para Capturar o ClienteRepository
    public ClienteService(ClienteRepository clienteRepository, NotaFiscalRepository notaFiscalRepository) {
        this.clienteRepository = clienteRepository;
        this.notaFiscalRepository = notaFiscalRepository;
    }

    // Listar Clientes
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorCodigo(Long codigo) {
        Optional<Cliente> clienteOptinal = clienteRepository.findByCodigo(codigo);

        if (clienteOptinal.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        Cliente cliente = clienteOptinal.get();
        return cliente;
    }

    // Adicionar Cliente
    public Cliente cadastrar(ClienteDTO dto) {
        if (clienteRepository.existsByCodigo(dto.codigo())) {
            throw new IllegalArgumentException("Já existe um cliente com esse código");
        }

        Cliente novoCliente = new Cliente(
                dto.codigo(),
                dto.nome()
        );

        return clienteRepository.save(novoCliente);
    }

    // Atualizar Cliente
    public Cliente atualizar(Long codigo, ClienteUpdateDTO dto) {

        // Verificar o cliente
        Optional<Cliente> clienteOptinal = clienteRepository.findByCodigo(codigo);
        if (clienteOptinal.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        Cliente cliente = clienteOptinal.get();
        cliente.setNome(dto.nome());
        return clienteRepository.save(cliente);

    }

    // Deletar Cliente
    public void deletar(Long codigo) {

        // Verificar o cliente
        Optional<Cliente> clienteOptinal = clienteRepository.findByCodigo(codigo);
        if (clienteOptinal.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        // Verificar se o cliente tem notas fiscais relacionadas a ele
        if (notaFiscalRepository.existsByNumero(codigo)) {
            throw new IllegalArgumentException("Cliente possui notas fiscais e não pode ser excluído");
        }

        Cliente cliente = clienteOptinal.get();

        clienteRepository.delete(cliente);

    }
}
