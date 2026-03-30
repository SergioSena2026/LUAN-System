package com.drboard.luan_gestor_tickets.modelo;

import jakarta.persistence.*;

@Entity // Le dice a spring esta clase es una tabla de la base de datos
@Table(name = "clientes")
public class Cliente {

    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @Column(name = "telefono", nullable = false, length = 20)
    private String telefono;

    @Column(name = "whatsapp", nullable = false, length = 20)
    private String whatsapp;

    @Column(name = "correo", nullable = true, length = 255)
    private String correo;

    @Column(name = "direccion", nullable = true, length = 255)
    private String direccion;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true; // true = visible, false = eliminado

    //CONSTRUCTORES
    //Constructor Vacío
    public Cliente() {
    }
    //Constructor Datos Obligatorios
    public Cliente(String nombre, String apellido, String telefono, String whatsapp) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.whatsapp = whatsapp;
        this.activo = true; // Por defecto, nuevo cliente está activo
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
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    //ToString
    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono='" + telefono + '\'' +
                ", whatsapp='" + whatsapp + '\'' +
                ", correo='" + correo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", activo=" + activo +
                '}';
    }
}
