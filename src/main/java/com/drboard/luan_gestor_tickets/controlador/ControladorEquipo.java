package com.drboard.luan_gestor_tickets.controlador;

import com.drboard.luan_gestor_tickets.modelo.Equipo;
import com.drboard.luan_gestor_tickets.servicio.ServicioEquipo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ← Esta clase manejará peticiones web y devolverá JSON/XML
@RequestMapping("/api/equipos") // ← Todas las URLs empezarán con /api/equipos
public class ControladorEquipo {
    @Autowired // ← Spring inyecta automáticamente el servicio aquí
    private ServicioEquipo servicioEquipo;


    // POST /api/equipos - Crear nuevo equipo
    @PostMapping // ← Maneja peticiones POST a /api/equipos
    public Equipo crearEquipo(@RequestBody Equipo equipo) { // @RequestBody ← Toma el JSON del request y lo convierte en objeto Equipo
        return servicioEquipo.crearEquipo(equipo);
    }

    // GET /api/equipos - Obtener todos los equipos
    @GetMapping // ← Maneja peticiones GET a /api/equipos
    public List<Equipo> obtenerTodosLosEquipos () {
        return servicioEquipo.obtenerTodosLosEquipos();
    }

    // GET /api/equipos/{id} - Buscar equipo por ID
    @GetMapping("/{id}")
    public Equipo buscarEquipoPorId (@PathVariable Long id) {
        return servicioEquipo.buscarEquipoPorId(id);
    }

    // PUT /api/equipos/{id} - Actualizar equipo
    @PutMapping("/{id}")
    public Equipo actualizarEquipo (@PathVariable Long id, @RequestBody Equipo equipo) {
        equipo.setId(id);
        return servicioEquipo.actualizarEquipo(equipo);
    }

    // DELETE /api/equipos/{id} - Eliminar equipo
    @DeleteMapping("/{id}")
    public boolean eliminarEquipo (@PathVariable Long id) {
        return servicioEquipo.eliminarEquipo(id);
    }
}
