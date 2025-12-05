package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Cliente;
import org.example.DTO.Evento;
import org.hibernate.Session;




public class EventoDAO {
    public void CrearEvento(Evento evento) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(evento);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Evento> ObtenerEventos() {
        try (Session session = HibernateUtils.getSession()) {
            CriteriaBuilder builder =  session.getCriteriaBuilder();
            CriteriaQuery<Evento> criteria = builder.createQuery(Evento.class);
            Root<Evento> root = criteria.from(Evento.class);
            criteria.select(root);
            return session.createQuery(criteria).getResultList();
        }
    }

    public void ActualizarEvento(Integer idEvento, Integer idCliente, LocalDate fechaEvento, String descripcion, String tipoEvento, String estado) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Evento evento = session.get(Evento.class, idEvento);
            if (evento != null) {
                evento.setIdCliente(idCliente);
                evento.setFechaEvento(fechaEvento);
                evento.setDescripcion(descripcion);
                evento.setTipoEvento(tipoEvento);
                session.update(evento);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EliminarEvento(Integer idEvento) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Evento evento = session.get(Evento.class, idEvento);
            if (evento!= null) {
                session.delete(evento);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Evento> ObtenerEventosPorClienteYFecha(LocalDate fechaInicio, LocalDate fechaFin, int idCliente) {
        try (Session session = HibernateUtils.getSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Evento> query = builder.createQuery(Evento.class);
            Root<Evento> root = query.from(Evento.class);

            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            // Fecha criteria
            if (fechaInicio != null && fechaFin != null) {
                predicates.add(builder.between(root.get("fechaEvento"), fechaInicio, fechaFin));
            } else if (fechaInicio != null) {
                predicates.add(builder.equal(root.get("fechaEvento"), fechaInicio));
            }

            // Cliente criteria
            if (idCliente > 0) {
                predicates.add(builder.equal(root.get("idCliente"), idCliente));
            }
            // Add where clause only if there are predicates
            if (!predicates.isEmpty()) {
                query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            }
            return session.createQuery(query).getResultList();
        }catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
}
}
