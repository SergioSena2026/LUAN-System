package com.drboard.luan_gestor_tickets.repositorio;

import com.drboard.luan_gestor_tickets.modelo.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorioEquipo extends JpaRepository<Equipo, Long> {
    // NUEVO: Obtener solo equipos activos (no eliminados)
    List<Equipo> findByActivoTrue();

    // NUEVO: Obtener solo equipos eliminados (por si quieres una papelera)
    List<Equipo> findByActivoFalse();

    // NOTA: findAll() sigue trayendo TODOS (activos e inactivos)
}
