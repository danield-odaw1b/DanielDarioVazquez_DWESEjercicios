package org.example.crudalumnos.service;

import org.example.crudalumnos.errors.FindException;
import org.example.crudalumnos.errors.StateException;
import org.example.crudalumnos.errors.UsuarioException;
import org.example.crudalumnos.model.Alumno;
import org.example.crudalumnos.repository.AlumnoRepositoryImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlumnoService {
    private AlumnoRepositoryImpl alumnoRepository;

    public AlumnoService(AlumnoRepositoryImpl alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public List<Alumno> obtenerAlumnos(){
        return alumnoRepository.findAll();
    }

    public Alumno obtenerPorId(Long id){
        Alumno alumno = alumnoRepository.findById(id);
        if (alumno == null){
            throw new FindException("No hay ningún alumno con el Id: " + id);
        }
        return alumno;
    }

    public List<Alumno> contienenPalabra(String palabra){
        if (palabra == ""){
            return alumnoRepository.findAll();
        }
        List<Alumno> listaPalabras = alumnoRepository.findByName(palabra);
        return listaPalabras;
    }

    public Alumno buscarPorUsuario(String usuario){
        if (alumnoRepository.findByUser(usuario) != null){
            throw new UsuarioException("Ya existe un alumno con ese nombre de usuario");
        }
        return null;
    }

    public Alumno guardarAlumno(Alumno alumno){
        return alumnoRepository.save(alumno);
    }

    public Alumno borrarAlumno(Long id){
        Alumno alumno = alumnoRepository.findById(id);
        if (alumno == null){
            throw new FindException("No hay ningún alumno con este Id");
        }
        if (alumno.isActivo()){
            throw new StateException("No se puede eliminar a un alumno activo");
        }
        return alumnoRepository.delete(alumno);
    }

    public Alumno cambiarEstado(Long id, boolean aux){
        Alumno alumno = alumnoRepository.findById(id);
        boolean bool = alumnoRepository.changeStatus(alumno, aux);
         if (bool) {
             return alumno;
         }
         if (!bool){
             throw new StateException("El alumno ya está ");
         }
         throw new FindException("El alumno no existe");
    }

    public Alumno editarAlumno(Alumno alumno){
        if (alumnoRepository.findById(alumno.getId()).getNombreUsuario().equals(alumno.getNombreUsuario())){
            return alumnoRepository.save(alumno);
        } else if(alumnoRepository.findByUser(alumno.getNombreUsuario()) == null)  {
            return alumnoRepository.save(alumno);
        }
        throw new UsuarioException("Ya existe un alumno con ese nombre de usuario");
    }

}
