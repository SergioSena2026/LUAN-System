package com.drboard.luan_gestor_tickets.repositorio;

import com.drboard.luan_gestor_tickets.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepositorioCliente extends JpaRepository<Cliente, Long> {
    // NUEVO: Obtener solo clientes activos (no eliminados)
    List<Cliente> findByActivoTrue();

    // NUEVO: Obtener solo clientes eliminados (por si quieres una papelera)
    List<Cliente> findByActivoFalse();

    // NOTA: findAll() sigue trayendo TODOS (activos e inactivos)
}
