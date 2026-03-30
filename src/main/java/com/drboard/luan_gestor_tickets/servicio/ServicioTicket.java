package com.drboard.luan_gestor_tickets.servicio;

import com.drboard.luan_gestor_tickets.modelo.EstadoTicket;
import com.drboard.luan_gestor_tickets.modelo.Ticket;
import com.drboard.luan_gestor_tickets.repositorio.RepositorioTicket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioTicket {
    @Autowired
    private RepositorioTicket repositorioTicket;

    @Autowired
    private ServicioCliente servicioCliente;

    @Autowired
    private ServicioEquipo servicioEquipo;

    @Autowired
    private ServicioTecnico servicioTecnico;

    // ========== CREAR (modificado para asegurar activo = true) ==========
    public Ticket crearTicket(Ticket nuevoTicket) {
        // VALIDAR QUE EXISTEN (usando métodos que incluyen eliminados)
        if (servicioCliente.buscarClientePorIdIncluyendoEliminados(nuevoTicket.getClienteId()) == null) {
            throw new RuntimeException("Cliente no existe");
        }
        if (servicioEquipo.buscarEquipoPorIdIncluyendoEliminados(nuevoTicket.getEquipoId()) == null) {
            throw new RuntimeException("Equipo no existe");
        }
        if (servicioTecnico.buscarTecnicoPorIdIncluyendoEliminados(nuevoTicket.getTecnicoId()) == null) {
            throw new RuntimeException("Técnico no existe");
        }
        // ASIGNAR ESTADO INICIAL
        nuevoTicket.setEstado(EstadoTicket.ASIGNADO);
        // NUEVO: Asegurar que el ticket está activo
        nuevoTicket.setActivo(true);

        return repositorioTicket.save(nuevoTicket);
    }

    // ========== LISTAR TODOS LOS TICKETS (AHORA SOLO ACTIVOS) ==========
    public List<Ticket> obtenerTodosLosTickets () {
        return repositorioTicket.findByActivoTrue(); // CAMBIADO: antes era findAll()
    }

    // ========== NUEVO: LISTAR TODOS INCLUYENDO ELIMINADOS ==========
    public List<Ticket> obtenerTodosLosTicketsIncluyendoEliminados() {
        return repositorioTicket.findAll();
    }

    // ========== BUSCAR TICKET POR ID (SOLO SI ESTÁ ACTIVO) ==========
    public Ticket buscarTicketPorId (Long id) {
        Ticket ticket = repositorioTicket.findById(id).orElse(null);
        // NUEVO: Solo devolver si está activo
        if (ticket != null && ticket.getActivo()) {
            return ticket;
        }
        return null;
    }

    // ========== NUEVO: BUSCAR TICKET POR ID INCLUYENDO ELIMINADOS ==========
    public Ticket buscarTicketPorIdIncluyendoEliminados(Long id) {
        return repositorioTicket.findById(id).orElse(null);
    }

    // ========== ACTUALIZAR TICKET (modificado) ==========
    public Ticket actualizarTicket (Ticket ticketAActualizar) {
        // NUEVO: Verificar que existe y está activo
        Ticket existente = repositorioTicket.findById(ticketAActualizar.getId()).orElse(null);
        if (existente == null || !existente.getActivo()) {
            return null;
        }

        // VALIDAR RELACIONES (usando métodos que incluyen eliminados)
        if (servicioCliente.buscarClientePorIdIncluyendoEliminados(ticketAActualizar.getClienteId()) == null) {
            throw new RuntimeException("Cliente no existe");
        }
        if (servicioEquipo.buscarEquipoPorIdIncluyendoEliminados(ticketAActualizar.getEquipoId()) == null) {
            throw new RuntimeException("Equipo no existe");
        }
        if (servicioTecnico.buscarTecnicoPorIdIncluyendoEliminados(ticketAActualizar.getTecnicoId()) == null) {
            throw new RuntimeException("Técnico no existe");
        }

        // NUEVO: Mantener el estado activo del existente
        ticketAActualizar.setActivo(existente.getActivo());

        return repositorioTicket.save(ticketAActualizar);
    }

    // ========== ELIMINAR TICKET (AHORA ES LÓGICO) ==========
    public boolean eliminarTicket (Long id){
        Ticket ticketAEliminar = repositorioTicket.findById(id).orElse(null);
        // NUEVO: Solo si existe y está activo
        if (ticketAEliminar != null && ticketAEliminar.getActivo()) {
            ticketAEliminar.setActivo(false); // NO BORRAMOS, solo marcamos como inactivo
            repositorioTicket.save(ticketAEliminar);
            return true;
        }
        return false;
    }

    // ========== NUEVO: RECUPERAR TICKET ELIMINADO ==========
    public boolean recuperarTicket(Long id) {
        Ticket ticket = repositorioTicket.findById(id).orElse(null);
        if (ticket != null && !ticket.getActivo()) {
            ticket.setActivo(true);
            repositorioTicket.save(ticket);
            return true;
        }
        return false;
    }

    // ========== NUEVOS MÉTODOS ÚTILES ==========

    // Obtener tickets activos por técnico
    public List<Ticket> obtenerTicketsPorTecnico(Long tecnicoId) {
        return repositorioTicket.findByTecnicoIdAndActivoTrue(tecnicoId);
    }

    // Obtener tickets activos por cliente
    public List<Ticket> obtenerTicketsPorCliente(Long clienteId) {
        return repositorioTicket.findByClienteIdAndActivoTrue(clienteId);
    }

    // Obtener tickets activos por equipo
    public List<Ticket> obtenerTicketsPorEquipo(Long equipoId) {
        return repositorioTicket.findByEquipoIdAndActivoTrue(equipoId);
    }

    // Obtener tickets activos por estado
    public List<Ticket> obtenerTicketsPorEstado(EstadoTicket estado) {
        return repositorioTicket.findByEstadoAndActivoTrue(estado);
    }

    // Contar tickets activos de un técnico (para dashboard)
    public Long contarTicketsActivosPorTecnico(Long tecnicoId) {
        return repositorioTicket.countTicketsActivosByTecnicoId(tecnicoId);
    }
}
