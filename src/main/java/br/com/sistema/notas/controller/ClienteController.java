package br.com.sistema.notas.controller;

import br.com.sistema.notas.dto.ClienteDTO;
import br.com.sistema.notas.dto.ClienteUpdateDTO;
import br.com.sistema.notas.model.Cliente;
import br.com.sistema.notas.service.ClienteService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    // Injection
    private final ClienteService clienteService;

    // Construtor
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarClientes();
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Cliente> buscarPorCodigo(@PathVariable Long codigo) {
        Cliente cliente = clienteService.buscarPorCodigo(codigo);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }

    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody @Valid ClienteDTO dto) {
        Cliente clienteSalvo = clienteService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
    }

    @PatchMapping("/{codigo}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long codigo, @RequestBody ClienteUpdateDTO dto) {
        Cliente clienteAtualizado = clienteService.atualizar(codigo, dto);
        return ResponseEntity.status(HttpStatus.OK).body(clienteAtualizado);
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable Long codigo) {

        clienteService.deletar(codigo);

        return ResponseEntity.noContent().build();
    }

}
