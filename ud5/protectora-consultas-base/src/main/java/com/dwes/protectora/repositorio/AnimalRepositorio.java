package com.dwes.protectora.repositorio;

import com.dwes.protectora.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface AnimalRepositorio extends JpaRepository<Animal, Long> {
    List<Animal> findByEspecieNombreOrderByNombre(String nombre);
    List<Animal> findByAdoptanteIsNullOrderByFechaIngreso();
    List<Animal> findByFechaIngresoBetweenOrderByFechaIngreso(LocalDate fecha1, LocalDate fecha2);
    List<Animal> findByAnioNacimientoLessThanEqualOrderByAnioNacimientoAscNombreAsc(Integer anio);
    List<Animal> findByNombreStartingWithIgnoreCaseOrderByNombre(String palabra);
    List<Animal> findByFichaVacunadoFalseAndEspecieNombreOrderByNombre(String nombre);
    List<Animal> findByVoluntariosEmailOrderByNombre(String email);
    List<Animal> findByVoluntariosIsEmptyOrderByNombre();
    List<Animal> findByFichaUltimaRevisionBeforeOrderByFichaUltimaRevisionAsc(LocalDate fecha);
    Boolean existsByFichaIsNull();

    List<Animal> findTop3ByAdoptanteIsNullOrderByFechaIngreso();
    List<Animal> findByAnioNacimientoBetweenOrderByNombre(Integer fecha1, Integer fecha2);
    List<Animal> findByNombreContainingOrderByNombre(String contiene);

    @Query("SELECT AVG(a.anioNacimiento) FROM Animal a")
    Double anioNacimientoMedio();

    List<Animal> findByAdoptanteNombreOrderByNombre(String nombre);


}