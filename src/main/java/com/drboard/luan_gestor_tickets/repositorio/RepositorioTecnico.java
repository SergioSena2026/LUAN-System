package com.drboard.luan_gestor_tickets.repositorio;

import com.drboard.luan_gestor_tickets.modelo.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorioTecnico extends JpaRepository<Tecnico, Long> {
    // NUEVO: Obtener solo técnicos activos (no eliminados)
    List<Tecnico> findByActivoTrue();

    // NUEVO: Obtener solo técnicos eliminados (por si quieres una papelera)
    List<Tecnico> findByActivoFalse();

    // NOTA: findAll() sigue trayendo TODOS (activos e inactivos)
}
