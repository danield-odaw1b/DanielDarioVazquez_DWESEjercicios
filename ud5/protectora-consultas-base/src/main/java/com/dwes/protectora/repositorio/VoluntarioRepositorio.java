package com.dwes.protectora.repositorio;

import com.dwes.protectora.model.Voluntario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VoluntarioRepositorio extends JpaRepository<Voluntario, Long> {
     @Query("SELECT v FROM Voluntario " +
             "v WHERE size(v.animales) > 12 " +
             "ORDER BY v.nombre")
     List<Voluntario> voluntariosMasDe12();

}