package com.drboard.luan_gestor_tickets.repositorio;

import com.drboard.luan_gestor_tickets.modelo.EstadoTicket;
import com.drboard.luan_gestor_tickets.modelo.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RepositorioTicket extends JpaRepository<Ticket, Long> {
    // Obtener solo tickets activos (no eliminados)
    List<Ticket> findByActivoTrue();

    // Obtener tickets activos por técnico
    List<Ticket> findByTecnicoIdAndActivoTrue(Long tecnicoId);

    // Obtener tickets activos por cliente
    List<Ticket> findByClienteIdAndActivoTrue(Long clienteId);

    // Obtener tickets activos por equipo
    List<Ticket> findByEquipoIdAndActivoTrue(Long equipoId);

    // Obtener tickets activos por estado
    List<Ticket> findByEstadoAndActivoTrue(EstadoTicket estado);

    // ========== MÉTODO PARA CONTAR TICKETS ACTIVOS (para dashboard) ==========
    @Query("SELECT COUNT(t) FROM Ticket t WHERE t.tecnicoId = :tecnicoId AND t.estado IN ('ASIGNADO', 'EN_DIAGNOSTICO', 'DIAGNOSTICO_COMPLETADO', 'PENDIENTE_PRESUPUESTO', 'PRESUPUESTO_APROBADO', 'EN_REPARACION', 'EN_PRUEBAS', 'LISTO_PARA_RECOGER') AND t.activo = true")
    Long countTicketsActivosByTecnicoId(@Param("tecnicoId") Long tecnicoId);
}
