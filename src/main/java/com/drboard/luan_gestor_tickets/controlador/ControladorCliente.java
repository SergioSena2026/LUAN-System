package com.drboard.luan_gestor_tickets.controlador;

import com.drboard.luan_gestor_tickets.modelo.Cliente;
import com.drboard.luan_gestor_tickets.servicio.ServicioCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ← Esta clase manejará peticiones web y devolverá JSON/XML
@RequestMapping("/api/clientes") // ← Todas las URLs empezarán con /api/clientes
public class ControladorCliente {
    @Autowired // ← Spring inyecta automáticamente el servicio aquí
    private ServicioCliente servicioCliente;

    // POST /api/clientes - Crear nuevo cliente
    @PostMapping // ← Maneja peticiones POST a /api/clientes
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        // @RequestBody ← Toma el JSON del request y lo convierte en objeto Cliente
        return servicioCliente.crearCliente(cliente);
    }

    // GET /api/clientes - Obtener todos los clientes
    @GetMapping // ← Maneja peticiones GET a /api/clientes
    public List<Cliente> obtenerTodosLosClientes() {
        return servicioCliente.obtenerTodosLosClientes();
    }

    // GET /api/clientes/{id} - Buscar cliente por ID
    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id) {
        return servicioCliente.buscarClientePorId(id);
    }

    // PUT /api/clientes/{id} - Actualizar cliente
    @PutMapping("/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        cliente.setId(id); // Asegurar que usa el ID de la URL
        return servicioCliente.actualizarCliente(cliente);
    }

    // DELETE /api/clientes/{id} - Eliminar cliente
    @DeleteMapping("/{id}")
    public boolean eliminarCliente(@PathVariable Long id) {
        return servicioCliente.eliminarCliente(id);
    }
}
