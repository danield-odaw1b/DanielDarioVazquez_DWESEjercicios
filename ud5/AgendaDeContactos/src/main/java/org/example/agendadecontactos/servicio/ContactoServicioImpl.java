package org.example.agendadecontactos.servicio;

import org.example.agendadecontactos.modelo.Contacto;
import org.example.agendadecontactos.repositorio.ContactoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoServicioImpl implements ContactoServicio {
    private ContactoRepositorio repositorio;

    public ContactoServicioImpl(ContactoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Contacto> listar() { return repositorio.findAll(); }

    @Override
    public Contacto guardarContacto(Contacto contacto){
        return repositorio.save(contacto);
    }

}
