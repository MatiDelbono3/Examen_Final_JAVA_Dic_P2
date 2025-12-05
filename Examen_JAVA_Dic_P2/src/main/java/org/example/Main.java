package org.example;

import java.time.LocalDate;

import org.example.DTO.Evento;

import org.example.Repositories.EventoDAO;
import org.example.Services.EventoService;


public class Main {

    public static void main(String[] args) {


        EventoService eventoService = new EventoService(new EventoDAO());


        try {
            Evento nuevoEvento = new Evento( 4, 2, LocalDate.of (2025, 05, 20), "conferencia de marketing", "conferencia", "finalizado");
            eventoService.CrearEvento(nuevoEvento);
            System.out.println("Evento creado con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear evento: " + e.getMessage());
        }


        try {
            System.out.println("Listado de eventos:");
            eventoService.ObtenerEventos().forEach(evento -> {
                System.out.println(evento.getIdEvento() + " ");
            });
        } catch (Exception e) {
            System.out.println("Error al obtener eventos: " + e.getMessage());
        }


        try {
            eventoService.ActualizarEvento(1, 1, LocalDate.of(2025, 06, 01), "Seminario de innovacion tecnologica", "Seminario", "En proceso");
            System.out.println("Evento actualizado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar evento: " + e.getMessage());
        }


        try {
            eventoService.EliminarEvento(1);
            System.out.println("Evento eliminado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al eliminar evento: " + e.getMessage());
        }



    }
}