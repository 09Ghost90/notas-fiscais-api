package br.com.sistema.notas.dto;

import br.com.sistema.notas.model.ItemNotaFiscal;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public record NotaFiscalDTO (

        @NotNull(message = "O número da nota é obrigatório")
        Long numero,

        @NotNull(message = "A data de emissão é obrigatória")
        LocalDate dataEmissao,

        @NotNull(message = "O código do cliente é obrigatório")
        Long codigoCliente,

        // Total da Nota deve ser calculado no Service

        @NotEmpty(message = "A nota deve ter pelo mnos um item")
        List<@Valid ItemNotaFiscalDTO> itens

){}
