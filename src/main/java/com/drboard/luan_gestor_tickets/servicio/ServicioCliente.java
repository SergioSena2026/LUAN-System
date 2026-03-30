package com.drboard.luan_gestor_tickets.servicio;

import com.drboard.luan_gestor_tickets.modelo.Cliente;
import com.drboard.luan_gestor_tickets.repositorio.RepositorioCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioCliente {

    @Autowired //Inyecta automáticamente una instancia de RepositorioEquipo aquí
    private RepositorioCliente repositorioCliente;

    //CREAR
    public Cliente crearCliente(Cliente nuevoCliente) {
        nuevoCliente.setActivo(true); // Por si acaso
        return repositorioCliente.save(nuevoCliente);
    }

    //LISTAR TODOS LOS CLIENTES ACTIVOS (NO ELIMINADOS)
    public List<Cliente> obtenerTodosLosClientes() {
        return repositorioCliente.findByActivoTrue(); // Solo activos
    }

    //LISTAR TODOS (INCLUYENDO ELIMINADOS) - para administración
    public List<Cliente> obtenerTodosLosClientesIncluyendoEliminados() {
        return repositorioCliente.findAll(); // Trae todos
    }

    //BUSCAR CLIENTE POR ID (solo si está activo)
    public Cliente buscarClientePorId(Long id) {
        Cliente cliente = repositorioCliente.findById(id).orElse(null);
        // Solo devolvemos si está activo
        if (cliente != null && cliente.getActivo()) {
            return cliente;
        }
        return null;
    }

    //BUSCAR CLIENTE POR ID (INCLUYENDO ELIMINADOS)
    public Cliente buscarClientePorIdIncluyendoEliminados(Long id) {
        return repositorioCliente.findById(id).orElse(null);
    }

    //ACTUALIZAR CLIENTE - igual, pero solo si existe y está activo
    public Cliente actualizarCliente(Cliente clienteAActualizar) {
        // Verificar que el cliente existe y está activo
        Cliente existente = repositorioCliente.findById(clienteAActualizar.getId()).orElse(null);
        if (existente != null && existente.getActivo()) {
            return repositorioCliente.save(clienteAActualizar);
        }
        return null;
    }

    //ELIMINAR CLIENTE (AHORA ES LÓGICO)
    public boolean eliminarCliente(Long id) {
        Cliente cliente = repositorioCliente.findById(id).orElse(null);
        if (cliente != null && cliente.getActivo()) {
            cliente.setActivo(false); // NO BORRAMOS, solo marcamos como inactivo
            repositorioCliente.save(cliente);
            return true;
        }
        return false;
    }

    // RECUPERAR CLIENTE ELIMINADO (si quieres una papelera)
    public boolean recuperarCliente(Long id) {
        Cliente cliente = repositorioCliente.findById(id).orElse(null);
        if (cliente != null && !cliente.getActivo()) {
            cliente.setActivo(true); // Lo reactivamos
            repositorioCliente.save(cliente);
            return true;
        }
        return false;
    }
}
