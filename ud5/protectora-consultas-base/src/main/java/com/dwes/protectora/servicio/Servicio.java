package com.dwes.protectora.servicio;

import com.dwes.protectora.model.Animal;
import com.dwes.protectora.model.Especie;
import com.dwes.protectora.model.FichaVeterinaria;
import com.dwes.protectora.model.Voluntario;
import com.dwes.protectora.repositorio.AnimalRepositorio;
import com.dwes.protectora.repositorio.EspecieRepositorio;
import com.dwes.protectora.repositorio.VoluntarioRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class Servicio {
    private AnimalRepositorio animalRepositorio;
    private EspecieRepositorio especieRepositorio;
    private VoluntarioRepositorio voluntarioRepositorio;

    public Servicio(AnimalRepositorio animalRepositorio, EspecieRepositorio especieRepositorio, VoluntarioRepositorio voluntarioRepositorio) {
        this.animalRepositorio = animalRepositorio;
        this.especieRepositorio = especieRepositorio;
        this.voluntarioRepositorio = voluntarioRepositorio;
    }

    public List<Animal> pregunta1(String nombre){
        return animalRepositorio.findByEspecieNombreOrderByNombre(nombre);
    }

    public List<Animal> pregunta2(){
        return animalRepositorio.findByAdoptanteIsNullOrderByFechaIngreso();
    }

    public List<Animal> pregunta3(LocalDate fecha1, LocalDate fecha2){
        return animalRepositorio.findByFechaIngresoBetweenOrderByFechaIngreso(fecha1, fecha2);
    }

    public List<Animal> pregunta4(Integer anio){
        return animalRepositorio.findByAnioNacimientoLessThanEqualOrderByAnioNacimientoAscNombreAsc(anio);
    }

    public List<Animal> pregunta5(String palabra){
        return animalRepositorio.findByNombreStartingWithIgnoreCaseOrderByNombre(palabra);
    }

    public List<Animal> pregunta6(String nombre){
        return animalRepositorio.findByFichaVacunadoFalseAndEspecieNombreOrderByNombre(nombre);
    }

    public List<Animal> pregunta7(String email){
        return animalRepositorio.findByVoluntariosEmailOrderByNombre(email);
    }

    public List<Animal> pregunta8(){
        return animalRepositorio.findByVoluntariosIsEmptyOrderByNombre();
    }

    public List<Animal> pregunta9(LocalDate fecha){
        return animalRepositorio.findByFichaUltimaRevisionBeforeOrderByFichaUltimaRevisionAsc(fecha);
    }

    public Integer pregunta10(String nombre){
        return especieRepositorio.countByNombreAndAnimalesAdoptanteIsNull(nombre);
    }

    public Boolean pregunta11(){
        return animalRepositorio.existsByFichaIsNull();
    }

    public List<Especie> pregunta12(){
        return especieRepositorio.especiesOrdenadas();
    }

    public List<Voluntario> pregunta13(){
        return voluntarioRepositorio.voluntariosMasDe12();
    }

    public List<Animal> pregunta14(){
        return animalRepositorio.findTop3ByAdoptanteIsNullOrderByFechaIngreso();
    }

    public List<Animal> pregunta15(Integer fecha1, Integer fecha2){
        return animalRepositorio.findByAnioNacimientoBetweenOrderByNombre(fecha1, fecha2);
    }

    public List<Animal> pregunta16(String contiene){
        return animalRepositorio.findByNombreContainingOrderByNombre(contiene);
    }

    public List<Especie> pregunta17(String email){
        return especieRepositorio.especiesDeVoluntario(email);
    }

    public Double pregunta18(){
        return animalRepositorio.anioNacimientoMedio();
    }

    public List<Animal> pregunta19(String nombre){
        return animalRepositorio.findByAdoptanteNombreOrderByNombre(nombre);
    }
}