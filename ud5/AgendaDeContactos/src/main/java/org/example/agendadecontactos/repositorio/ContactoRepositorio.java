package org.example.agendadecontactos.repositorio;

import org.example.agendadecontactos.modelo.Contacto;
import org.springframework.context.annotation.Primary;

import java.util.List;

public interface ContactoRepositorio {
    List<Contacto> findAll();
    Contacto save(Contacto contacto);
}
