package org.example.agendadecontactos.servicio;

import org.example.agendadecontactos.modelo.Contacto;

import java.util.List;

public interface ContactoServicio {
    List<Contacto> listar();
    Contacto guardarContacto(Contacto contacto);
}
