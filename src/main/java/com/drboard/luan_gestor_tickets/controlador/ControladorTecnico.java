package com.drboard.luan_gestor_tickets.controlador;

import com.drboard.luan_gestor_tickets.modelo.Tecnico;
import com.drboard.luan_gestor_tickets.servicio.ServicioTecnico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // ← Esta clase manejará peticiones web y devolverá JSON/XML
@RequestMapping("/api/tecnicos") // ← Todas las URLs empezarán con /api/tecnicos
public class ControladorTecnico {
    @Autowired
    private ServicioTecnico servicioTecnico;

    // POST /api/tecnicos - Crear nuevo tecnico
    @PostMapping // ← Maneja peticiones POST a /api/tecnicos
    public Tecnico crearTecnico (@RequestBody Tecnico tecnico) {// @RequestBody ← Toma el JSON del request y lo convierte en objeto tecnico
        return servicioTecnico.crearTecnico(tecnico);
    }

    // GET /api/tecnicos - obtener todos los técnicos
    @GetMapping // ← Maneja peticiones GET a /api/tecnicos
    public List<Tecnico> obtenerTodosLosTecnicos() {
        return servicioTecnico.obtenerTodosLosTecnicos();
    }

    //GET /api/tecnicos/{id} - Buscar tecnico por id
    @GetMapping("/{id}")
    public Tecnico buscarTecnicoPorId (@PathVariable Long id){
        return servicioTecnico.buscarTecnicoPorId(id);
    }

    //PUT /api/tecnicos/{id} -Actualizar tecnico
    @PutMapping("/{id}")
    public Tecnico actualizarTecnico(@PathVariable Long id, @RequestBody Tecnico tecnico) {
        tecnico.setId(id);
        return servicioTecnico.actualizarTecnico(tecnico);
    }

    //DELETE /api/tecnicos/{id} - Eliminar tecnico
    @DeleteMapping("/{id}")
    public boolean eliminarTecnico(@PathVariable Long id) {
        return servicioTecnico.eliminarTecnico(id);
    }
}
