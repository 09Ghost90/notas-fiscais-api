package br.com.sistema.notas.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ItemNotaFiscalDTO (
        @NotNull(message = "O código do produto é obrigatório")
        Long codigoProduto,

        @NotNull(message = "A quantidade é obrigatória")
        @Positive(message = "A quantidade deve ser maior quero zero")
        Integer quantidade
) {}