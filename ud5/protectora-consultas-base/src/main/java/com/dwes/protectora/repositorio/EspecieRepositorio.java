package com.dwes.protectora.repositorio;

import com.dwes.protectora.model.Especie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
@Repository
public interface EspecieRepositorio extends JpaRepository<Especie, Long> {
    Integer countByNombreAndAnimalesAdoptanteIsNull(String nombre);

    @Query("SELECT e FROM Especie e " +
            "INNER JOIN Animal a " +
            "ON e.nombre LIKE a.especie.nombre " +
            "WHERE a.adoptante IS NULL " +
            "GROUP BY e ORDER BY COUNT(a) DESC")
    List<Especie> especiesOrdenadas();

    @Query("SELECT DISTINCT a.especie FROM Animal a " +
            "INNER JOIN a.voluntarios v " +
            "WHERE v.email = :email " +
            "ORDER BY a.especie.nombre")
    List<Especie> especiesDeVoluntario(@Param("email") String email);
}