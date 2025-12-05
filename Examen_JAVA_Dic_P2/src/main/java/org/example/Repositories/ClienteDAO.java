package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Cliente;
import org.hibernate.Session;


public class ClienteDAO {
    public List<Cliente> ObtenerClientes( String nombre, String direccion) {
        try (Session session = HibernateUtils.getSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Cliente> query = builder.createQuery(Cliente.class);
            Root<Cliente> root = query.from(Cliente.class);

            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();


            // Nombre criteria
            if (nombre != null && !nombre.isEmpty()) {
                predicates.add(builder.equal(root.get("nombre"), nombre));
            }

            // Direccion criteria
            if (direccion != null && !direccion.isEmpty()) {
                predicates.add(builder.like(root.get("direccion"), "%" + direccion + "%"));
            }

            // Add where clause only if there are predicates
            if (!predicates.isEmpty()) {
                query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            }

            // Usar TypedQuery en lugar de Query
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
