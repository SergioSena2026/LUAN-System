package com.drboard.luan_gestor_tickets.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name ="tickets")
public class Ticket {
    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "falla_reportada", nullable = false, length = 500)
    private String fallaReportada;

    // RELACIONES con Cliente, Equipo y Tecnico
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(name = "equipo_id", nullable = false)
    private Long equipoId;

    @Column(name = "tecnico_id", nullable = false)
    private Long tecnicoId;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoTicket estado;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDateTime fechaIngreso;

    @Column(name = "notas_tecnico", length = 1000)
    private String notasTecnico;

    @Column(name = "presupuesto")
    private Double presupuesto;

    @Column(name = "fecha_entrega_estimada")
    private LocalDate fechaEntregaEstimada;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true; // true = visible, false = eliminado


    //CONSTRUCTORES
    //Constructor Vacío
    public Ticket() {
    }
    //Constructor Datos Obligatorios
    public Ticket(String fallaReportada, Long clienteId, Long equipoId, Long tecnicoId, EstadoTicket estado, LocalDateTime fechaIngreso) {
        this.fallaReportada = fallaReportada;
        this.clienteId = clienteId;
        this.equipoId = equipoId;
        this.tecnicoId = tecnicoId;
        this.estado = estado;
        this.fechaIngreso = fechaIngreso;
        this.activo = true; // NUEVO: Por defecto activo
    }

    //METODOS GET
    public Long getId() {
        return id;
    }
    public String getFallaReportada() {
        return fallaReportada;
    }
    public Long getClienteId() {
        return clienteId;
    }
    public Long getEquipoId() {
        return equipoId;
    }
    public Long getTecnicoId() {
        return tecnicoId;
    }
    public EstadoTicket getEstado() {
        return estado;
    }
    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }
    public String getNotasTecnico() {
        return notasTecnico;
    }
    public Double getPresupuesto() {
        return presupuesto;
    }
    public LocalDate getFechaEntregaEstimada() {
        return fechaEntregaEstimada;
    }
    public Boolean getActivo() {
        return activo;
    }

    //MÉTODOS SET
    public void setId(Long id) {
        this.id = id;
    }
    public void setFallaReportada(String fallaReportada) {
        this.fallaReportada = fallaReportada;
    }
    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
    public void setEquipoId(Long equipoId) {
        this.equipoId = equipoId;
    }
    public void setTecnicoId(Long tecnicoId) {
        this.tecnicoId = tecnicoId;
    }
    public void setEstado(EstadoTicket estado) {
        this.estado = estado;
    }
    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public void setNotasTecnico(String notasTecnico) {
        this.notasTecnico = notasTecnico;
    }
    public void setPresupuesto(Double presupuesto) {
        this.presupuesto = presupuesto;
    }
    public void setFechaEntregaEstimada(LocalDate fechaEntregaEstimada) {
        this.fechaEntregaEstimada = fechaEntregaEstimada;
    }
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    //ToString
    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", fallaReportada='" + fallaReportada + '\'' +
                ", clienteId=" + clienteId +
                ", equipoId=" + equipoId +
                ", tecnicoId=" + tecnicoId +
                ", estado=" + estado +
                ", fechaIngreso=" + fechaIngreso +
                ", notasTecnico='" + notasTecnico + '\'' +
                ", presupuesto=" + presupuesto +
                ", fechaEntregaEstimada=" + fechaEntregaEstimada +
                ", activo=" + activo + // NUEVO: incluido en toString
                '}';
    }
}
