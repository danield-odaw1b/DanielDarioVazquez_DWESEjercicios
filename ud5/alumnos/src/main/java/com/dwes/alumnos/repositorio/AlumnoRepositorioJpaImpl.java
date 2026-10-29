package com.dwes.alumnos.repositorio;

import com.dwes.alumnos.domain.Alumno;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;

@Primary
public interface AlumnoRepositorioJpaImpl extends JpaRepository<Alumno, Long>,
AlumnoRepositorio{
}