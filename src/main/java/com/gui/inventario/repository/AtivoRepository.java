package com.gui.inventario.repository;

import com.gui.inventario.entity.Ativo;
import com.gui.inventario.enums.StatusAtivo;
import com.gui.inventario.enums.TipoAtivo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {

    boolean existsByNumeroSerie(String numeroSerie);

    boolean existsByPatrimonio(String patrimonio);

    List<Ativo> findByNomeContainingIgnoreCase(String nome);

    List<Ativo> findByStatus(StatusAtivo status);

    List<Ativo> findByTipo(TipoAtivo tipo);
}