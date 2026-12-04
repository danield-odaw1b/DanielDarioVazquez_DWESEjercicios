package org.example.crudalumnos.repository;

import org.example.crudalumnos.model.Alumno;

import java.util.List;

public interface AlumnoRepositorio {

    List<Alumno> findAll();

    Alumno findById(Long id);

    List<Alumno> findByName(String palabra);

    Alumno findByUser(String usuario);

    Alumno save(Alumno alumno);

    Alumno delete(Alumno alumno);

    Boolean changeStatus(Alumno alumno, boolean aux);

}
