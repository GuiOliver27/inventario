package com.gui.inventario.dto;

import com.gui.inventario.enums.StatusAtivo;
import com.gui.inventario.enums.TipoAtivo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AtivoResponse(
        Long id,
        String nome,
        TipoAtivo tipo,
        String numeroSerie,
        String patrimonio,
        String marca,
        String modelo,
        StatusAtivo status,
        String localizacao,
        String responsavel,
        LocalDate dataAquisicao,
        BigDecimal valor,
        String observacoes
) {
}