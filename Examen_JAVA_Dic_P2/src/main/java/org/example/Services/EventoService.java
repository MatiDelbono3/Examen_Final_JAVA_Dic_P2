package org.example.Services;

import java.time.LocalDate;
import java.util.List;

import org.example.DTO.Evento;
import org.example.Repositories.EventoDAO;

public class EventoService {

    private EventoDAO eventoDAO;

    public  EventoService( EventoDAO eventoDAO)
    {
        this.eventoDAO = eventoDAO;
    }

    public void CrearEvento(Evento evento) {

        if (evento.getIdCliente() == 0) {
            throw new IllegalArgumentException("El id de Cliente no es valido");
        }
        if (evento.getFechaEvento() == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        if (evento.getDescripcion() == null || evento.getDescripcion().isEmpty()) {
            throw new IllegalArgumentException("La descripcion del evento es obligatoria");
        }
        if (evento.getTipoEvento() == null || !evento.getTipoEvento().isEmpty()) {
            throw new IllegalArgumentException("El tipo de evento es obligatorio");
        }
        if (evento.getEstado() == null || !evento.getEstado().isEmpty()) {
            throw new IllegalArgumentException("El estado del evento es obligatorio");
        }

        eventoDAO.CrearEvento(evento);
    }

    public List<Evento> ObtenerEventos() {
        return eventoDAO.ObtenerEventos();
    }

    public void ActualizarEvento(Integer idEvento, Integer idCliente, LocalDate fechaEvento, String descripcion, String tipoEvento, String estado) {

        if (idEvento == null || idEvento <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }


        if (idCliente == null ) {
            throw new IllegalArgumentException("El id de cliente es obligatorio");
        }
        if (fechaEvento == null) {
            throw new IllegalArgumentException("La fecha del evento es obligatoria");
        }
        if (descripcion== null || descripcion.isEmpty()) {
            throw new IllegalArgumentException("La descripcion es obligatoria");
        }
        if (tipoEvento== null || tipoEvento.isEmpty()) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }
        if (estado== null || estado.isEmpty()) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }


        eventoDAO.ActualizarEvento(idEvento, idCliente, fechaEvento, descripcion, tipoEvento, estado);
    }

    public void EliminarEvento(Integer idEvento) {
        if (idEvento == null || idEvento<= 0) {
            throw new IllegalArgumentException("ID de evento no válido");
        }

        eventoDAO.EliminarEvento(idEvento);
    }
    public List<Evento> ObtenerEventosPorClienteYFecha(LocalDate fechaInicio, LocalDate fechaFin, int idCliente) {

        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        if ( idCliente <= 0) {
            throw new IllegalArgumentException("El Id de cliente debe ser > 0");
        }



        return eventoDAO.ObtenerEventosPorClienteYFecha(fechaInicio, fechaFin, idCliente);
    }
}

}
