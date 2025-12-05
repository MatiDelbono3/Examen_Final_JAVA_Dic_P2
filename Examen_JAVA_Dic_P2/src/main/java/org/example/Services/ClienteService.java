package org.example.Services;

import java.time.LocalDate;
import java.util.List;

import org.example.DTO.Cliente;
import org.example.Repositories.ClienteDAO;


public class ClienteService {

    private ClienteDAO clienteDAO;



    public List<Cliente> ObtenerClientes( String nombre, String direccion) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre debe ser obligatorio");
        }

        if (direccion!= null && direccion.length() < 2) {
            throw new IllegalArgumentException("La direccion debe tener al menos 2 caracteres");
        }

        return clienteDAO.ObtenerClientes(nombre, direccion);
    }
}