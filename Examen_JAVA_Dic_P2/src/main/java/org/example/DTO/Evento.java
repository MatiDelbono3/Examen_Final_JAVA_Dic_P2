package org.example.DTO;

import java.time.LocalDate;
import java.util.Date;

public class Evento {
    private int idEvento;
    private int idCliente;
    private LocalDate fechaEvento;
    private String descripcion;
    private String tipoEvento;
    private String estado;

    public Evento(int idEvento, int idCliente, LocalDate fechaEvento, String descripcion, String tipoEvento, String estado) {
        this.idEvento=idEvento;
        this.idCliente=idCliente;
        this.fechaEvento=fechaEvento;
        this.descripcion=descripcion;
        this.tipoEvento=tipoEvento;
        this.estado=estado;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDate fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
