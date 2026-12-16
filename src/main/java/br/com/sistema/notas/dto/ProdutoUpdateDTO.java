package br.com.sistema.notas.dto;

import java.math.BigDecimal;

public record ProdutoUpdateDTO (
        String descricao,
        BigDecimal valorUnitario
) {}