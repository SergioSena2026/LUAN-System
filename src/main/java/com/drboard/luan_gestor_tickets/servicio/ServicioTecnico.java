package com.drboard.luan_gestor_tickets.servicio;

import com.drboard.luan_gestor_tickets.modelo.Tecnico;
import com.drboard.luan_gestor_tickets.repositorio.RepositorioTecnico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioTecnico {
    @Autowired
    private RepositorioTecnico repositorioTecnico;

    //CREAR - igual, pero aseguramos que el técnico nuevo esté activo
    public Tecnico crearTecnico(Tecnico nuevoTecnico) {
        nuevoTecnico.setActivo(true); // Por si acaso
        return repositorioTecnico.save(nuevoTecnico);
    }

    //LISTAR TODOS LOS TÉCNICOS ACTIVOS (NO ELIMINADOS)
    public List<Tecnico> obtenerTodosLosTecnicos() {
        return repositorioTecnico.findByActivoTrue(); // Solo activos
    }

    //LISTAR TODOS (INCLUYENDO ELIMINADOS) - para administración
    public List<Tecnico> obtenerTodosLosTecnicosIncluyendoEliminados() {
        return repositorioTecnico.findAll(); // Trae todos
    }

    //BUSCAR TÉCNICO POR ID (solo si está activo)
    public Tecnico buscarTecnicoPorId(Long id) {
        Tecnico tecnico = repositorioTecnico.findById(id).orElse(null);
        // Solo devolvemos si está activo
        if (tecnico != null && tecnico.getActivo()) {
            return tecnico;
        }
        return null;
    }

    //BUSCAR TÉCNICO POR ID (INCLUYENDO ELIMINADOS)
    public Tecnico buscarTecnicoPorIdIncluyendoEliminados(Long id) {
        return repositorioTecnico.findById(id).orElse(null);
    }

    //ACTUALIZAR TÉCNICO - igual, pero solo si existe y está activo
    public Tecnico actualizarTecnico(Tecnico tecnicoAActualizar) {
        // Verificar que el Tecnico existe y está activo
        Tecnico existente = repositorioTecnico.findById(tecnicoAActualizar.getId()).orElse(null);
        if (existente != null && existente.getActivo()) {
            return repositorioTecnico.save(tecnicoAActualizar);
        }
        return null;
    }

    //ELIMINAR TÉCNICO (AHORA ES LÓGICO)
    public boolean eliminarTecnico(Long id) {
        Tecnico tecnico = repositorioTecnico.findById(id).orElse(null);
        if (tecnico != null && tecnico.getActivo()) {
            tecnico.setActivo(false); // NO BORRAMOS, solo marcamos como inactivo
            repositorioTecnico.save(tecnico);
            return true;
        }
        return false;
    }

    // RECUPERAR TÉCNICO ELIMINADO (si quieres una papelera)
    public boolean recuperarTecnico(Long id) {
        Tecnico tecnico = repositorioTecnico.findById(id).orElse(null);
        if (tecnico != null && !tecnico.getActivo()) {
            tecnico.setActivo(true); // Lo reactivamos
            repositorioTecnico.save(tecnico);
            return true;
        }
        return false;
    }
}
