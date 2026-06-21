package com.gui.inventario.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ativos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAtivo tipo;

    @Column(nullable = false, unique = true)
    private String numeroSerie;

    @Column(unique = true)
    private String patrimonio;

    private String marca;
    private String modelo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAtivo status;

    private String localizacao;
    private String responsavel;

    private LocalDate dataAquisicao;

    private BigDecimal valor;

    @Column(length = 1000)
    private String observacoes;
}