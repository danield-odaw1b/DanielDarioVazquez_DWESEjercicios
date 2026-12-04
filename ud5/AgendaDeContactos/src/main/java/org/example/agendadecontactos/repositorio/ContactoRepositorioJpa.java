package org.example.agendadecontactos.repositorio;

import org.example.agendadecontactos.modelo.Contacto;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;

@Primary
public interface ContactoRepositorioJpa extends JpaRepository<Contacto, Long>, ContactoRepositorio{
}
