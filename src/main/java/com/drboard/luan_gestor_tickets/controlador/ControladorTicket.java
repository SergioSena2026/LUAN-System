package com.drboard.luan_gestor_tickets.controlador;

import com.drboard.luan_gestor_tickets.modelo.Ticket;
import com.drboard.luan_gestor_tickets.servicio.ServicioTicket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ← Esta clase manejará peticiones web y devolverá JSON/XML
@RequestMapping("/api/tickets") // ← Todas las URLs empezarán con /api/tickets
public class ControladorTicket {

    @Autowired
    private ServicioTicket servicioTicket;

    // POST /api/tickets - Crear nuevo ticket
    @PostMapping // ← Maneja peticiones POST a /api/tickets
    public Ticket crearTicket (@RequestBody Ticket ticket) {// @RequestBody ← Toma el JSON del request y lo convierte en objeto ticket
        return servicioTicket.crearTicket(ticket);
    }

    // GET /api/tickets - obtener todos los tickets
    @GetMapping // ← Maneja peticiones GET a /api/tickets
    public List<Ticket> obtenerTodosLosTickets() {
        return servicioTicket.obtenerTodosLosTickets();
    }

    //GET /api/tickets/{id} - Buscar ticket por id
    @GetMapping("/{id}")
    public Ticket buscarTicketPorId (@PathVariable Long id){
        return servicioTicket.buscarTicketPorId(id);
    }

    //PUT /api/tickets/{id} -Actualizar ticket
    @PutMapping("/{id}")
    public Ticket actualizarTicket(@PathVariable Long id, @RequestBody Ticket ticket) {
        ticket.setId(id);
        return servicioTicket.actualizarTicket(ticket);
    }

    //DELETE /api/tickets/{id} - Eliminar ticket
    @DeleteMapping("/{id}")
    public boolean eliminarTicket(@PathVariable Long id) {
        return servicioTicket.eliminarTicket(id);
    }
}
