package com.gui.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AtivoRequest(
        @NotBlank String nome,
        @NotNull TipoAtivo tipo,
        @NotBlank String numeroSerie,
        String patrimonio,
        String marca,
        String modelo,
        @NotNull StatusAtivo status,
        String localizacao,
        String responsavel,
        LocalDate dataAquisicao,
        BigDecimal valor,
        String observacoes
        ) {
}
