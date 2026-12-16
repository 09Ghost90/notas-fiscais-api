package br.com.sistema.notas.controller;

import br.com.sistema.notas.dto.NotaFiscalDTO;
import br.com.sistema.notas.model.NotaFiscal;
import br.com.sistema.notas.service.NotaFiscalService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaFiscalController {

    // Injection Service
    private final NotaFiscalService notaFiscalService;

    // Construtor Service
    public NotaFiscalController(NotaFiscalService notaFiscalService) {
        this.notaFiscalService = notaFiscalService;
    }

    // {Emitir Nota Fiscal, Listar, Buscar}

    // Listar todas Notas Fiscais
    @GetMapping
    public List<NotaFiscal> listar() {
        return notaFiscalService.listarNotasFiscais();
    }

    // Buscar Nota Fiscal pelo número
    @GetMapping("/{numero}")
    public ResponseEntity<NotaFiscal> buscarPorNumero(@PathVariable Long numero) {
        NotaFiscal nota = notaFiscalService.buscarPorNumero(numero);
        return ResponseEntity.ok(nota);
    }

    // Cancelar Nota Fiscal
    @PatchMapping("/{numero}/cancelamento")
    public ResponseEntity<NotaFiscal> cancelar(@PathVariable Long numero) {
        NotaFiscal nota = notaFiscalService.cancelar(numero);
        return ResponseEntity.ok(nota);
    }

    // Emitir Nota Fiscal
    @PostMapping()
    public ResponseEntity<NotaFiscal> emitir(@Valid @RequestBody NotaFiscalDTO dto) {
        NotaFiscal notaFiscal = notaFiscalService.emitir(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(notaFiscal);
    }

}
