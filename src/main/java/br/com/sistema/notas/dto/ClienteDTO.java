package br.com.sistema.notas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteDTO(
        @NotNull(message = "O código é obrigatório")
        Long codigo,

        @NotBlank(message = "O nome é obrigatório")
        String nome
) {}