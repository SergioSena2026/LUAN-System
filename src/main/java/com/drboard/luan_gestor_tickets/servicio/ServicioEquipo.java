package com.drboard.luan_gestor_tickets.servicio;

import com.drboard.luan_gestor_tickets.modelo.Equipo;
import com.drboard.luan_gestor_tickets.repositorio.RepositorioEquipo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioEquipo {

    @Autowired //Inyecta automáticamente una instancia de RepositorioEquipo aquí
    private RepositorioEquipo repositorioEquipo;

    //CREAR
    public Equipo crearEquipo (Equipo nuevoEquipo) {
        nuevoEquipo.setActivo(true);
        return repositorioEquipo.save(nuevoEquipo);
    }

    //LISTAR TODOS LOS EQUIPOS
    public List<Equipo> obtenerTodosLosEquipos () {
        return repositorioEquipo.findByActivoTrue(); // solo activos
    }

    //LISTAR TODOS LOS EQUIPOS (INCLUYENDO ELIMINADOS) - para administración
    public List<Equipo> obtenerTodosLosEquiposIncluyendoEliminados() {
        return repositorioEquipo.findAll(); // Trae todos
    }

    //BUSCAR EQUIPO POR ID (solo si está activo)
    public Equipo buscarEquipoPorId (Long id) {
        Equipo equipo = repositorioEquipo.findById(id).orElse(null);
        // Solo devolvemos si está activo
        if  (equipo != null && equipo.getActivo()){
            return equipo;
        }
        return null;
    }

    //BUSCAR EQUIPO POR ID (INCLUYENDO ELIMINADOS)
    public Equipo buscarEquipoPorIdIncluyendoEliminados(Long id) {
        return repositorioEquipo.findById(id).orElse(null);
    }

    //ACTUALIZAR EQUIPO igual, pero solo si existe y está activo
    public Equipo actualizarEquipo (Equipo equipoAActualizar) {
        // Verificar que el cliente existe y está activo
        Equipo existente = repositorioEquipo.findById(equipoAActualizar.getId()).orElse(null);
        if (existente != null && existente.getActivo()) {
            return repositorioEquipo.save(equipoAActualizar);
        }
        return null;
    }

    //ELIMINAR EQUIPO (AHORA ES LÓGICO)
    public boolean eliminarEquipo (Long id) {
        Equipo equipoAEliminar = repositorioEquipo.findById(id).orElse(null);
        if (equipoAEliminar != null && equipoAEliminar.getActivo()) {
            equipoAEliminar.setActivo(false); // NO BORRAMOS, solo marcamos como inactivo
            repositorioEquipo.save(equipoAEliminar);
            return true;
        }
        return false;
    }

    // RECUPERAR EQUIPO ELIMINADO (si quieres una papelera)
    public boolean recuperarEquipo(Long id) {
        Equipo equipo = repositorioEquipo.findById(id).orElse(null);
        if (equipo != null && !equipo.getActivo()) {
            equipo.setActivo(true); // Lo reactivamos
            repositorioEquipo.save(equipo);
            return true;
        }
        return false;
    }
}
