package com.example.demo.model;

import jakarta.persistence.*;
@Entity
@Table(name = "direcciones")
public class Direcciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_direccion;
    private String calle;
    private int numero;
    private String barrio;
    private String municipio;
    private String estado;
    private String pais;

    public Direcciones(){}

    public Direcciones(String pais, String estado, String municipio, String barrio, int numero, String calle) {
        this.pais = pais;
        this.estado = estado;
        this.municipio = municipio;
        this.barrio = barrio;
        this.numero = numero;
        this.calle = calle;
    }

    public int getId_direccion() {
        return id_direccion;
    }

    public void setId_direccion(int id_direccion) {
        this.id_direccion = id_direccion;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}
