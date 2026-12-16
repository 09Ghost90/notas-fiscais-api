package br.com.sistema.notas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProdutoDTO (
        @NotNull(message = "O código é obrigatório")
        Long codigo,

        @NotBlank(message = "A mensagem é obrigatória")
        String descricao,

        @NotNull(message = "O valor é obrigatório")
        BigDecimal valorUnitario
){}
