package com.drboard.luan_gestor_tickets.modelo;

import jakarta.persistence.*;

@Entity // Le dice a spring esta clase es una tabla de la base de datos
@Table(name = "tecnicos")
public class Tecnico {
    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @Column(name = "especialidad", nullable = false, length = 100)
    private String especialidad;

    @Column(name = "telefono", nullable = true, length = 20)
    private String telefono;

    @Column(name = "whatsapp", nullable = true, length = 20)
    private String whatsapp;

    @Column(name = "correo", nullable = true, length = 100)
    private String correo;

    @Column(name = "direccion", nullable = true, length = 100)
    private String direccion;

    @Column(name = "estado")
    private boolean estado;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true; // true = visible, false = eliminado

    //CONSTRUCTORES
    //Constructor Vacío
    public Tecnico() {
    }
    //Constructor Datos Obligatorios
    public Tecnico(String nombre, String apellido, String especialidad, boolean estado) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.estado = estado;
        this.activo = true; // Por defecto, nuevo técnico está activo
    }

    //METODOS GET
    public Long getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getWhatsapp() {
        return whatsapp;
    }
    public String getCorreo() {
        return correo;
    }
    public String getDireccion() {
        return direccion;
    }
    public boolean isEstado() {
        return estado;
    }
    public Boolean getActivo() {
        return activo;
    }

    //MÉTODOS SET
    public void setId(Long id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    //ToString
    @Override
    public String toString() {
        return "Tecnico{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", telefono='" + telefono + '\'' +
                ", whatsapp='" + whatsapp + '\'' +
                ", correo='" + correo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", estado=" + estado +
                ", activo=" + activo +
                '}';
    }
}
