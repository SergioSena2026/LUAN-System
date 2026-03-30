package com.drboard.luan_gestor_tickets.modelo;

import jakarta.persistence.*;

@Entity // Le dice a spring esta clase es una tabla de la base de datos
@Table(name = "equipos")
public class Equipo {

    //ATRIBUTOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo", nullable = false, length = 100)
    private String tipo;

    @Column(name = "marca", nullable = false, length = 100)
    private String marca;

    @Column(name = "modelo", nullable = false, length = 100)
    private String modelo;

    @Column(name = "numeroSerie", nullable = true, length = 100)
    private String numeroSerie;

    @Column(name = "contrasenaAcceso", nullable = true, length = 100)
    private String contrasenaAcceso;

    @Column(name = "observacionesDeEntrada", nullable = false, length = 500)
    private String observacionesDeEntrada;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true; // true = visible, false = eliminado

    //CONSTRUCTORES
    //Constructor Vacío
    public Equipo() {
    }
    //Constructor Datos Obligatorios
    public Equipo(String tipo, String marca, String modelo, String observacionesDeEntrada) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.observacionesDeEntrada = observacionesDeEntrada;
        this.activo = true; // Por defecto, nuevo cliente está activo
    }

    //METODOS GET
    public Long getId() {
        return id;
    }
    public String getTipo() {
        return tipo;
    }
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public String getNumeroSerie() {
        return numeroSerie;
    }
    public String getContrasenaAcceso() {
        return contrasenaAcceso;
    }
    public String getObservacionesDeEntrada() {
        return observacionesDeEntrada;
    }
    public Boolean getActivo() {
        return activo;
    }

    //MÉTODOS SET
    public void setId(Long id) {
        this.id = id;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
    public void setContrasenaAcceso(String contrasenaAcceso) {
        this.contrasenaAcceso = contrasenaAcceso;
    }
    public void setObservacionesDeEntrada(String observacionesDeEntrada) {
        this.observacionesDeEntrada = observacionesDeEntrada;
    }
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    //ToString
    @Override
    public String toString() {
        return "Equipo{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", numeroSerie='" + numeroSerie + '\'' +
                ", contrasenaAcceso='" + contrasenaAcceso + '\'' +
                ", observacionesDeEntrada='" + observacionesDeEntrada + '\'' +
                ", activo=" + activo +
                '}';
    }
}
