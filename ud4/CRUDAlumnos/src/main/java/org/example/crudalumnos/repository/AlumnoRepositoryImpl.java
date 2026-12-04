package org.example.crudalumnos.repository;

import org.example.crudalumnos.model.Alumno;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AlumnoRepositoryImpl implements AlumnoRepositorio {
    private final List<Alumno> alumnos = new ArrayList<>();
    private Long siguienteId = 1L;
    public AlumnoRepositoryImpl() {
        alumnos.add(new Alumno(siguienteId++, "Ana García", 15, "anagarcia", true));
        alumnos.add(new Alumno(siguienteId++, "Luis Pérez", 16, "luisp", false));
        alumnos.add(new Alumno(siguienteId++, "Marta Ruiz", 14, "martar", true));
        alumnos.add(new Alumno(siguienteId++, "Pablo Sanz", 17, "pablos", true));
    }

    @Override
    public List<Alumno> findAll(){ return alumnos; }

    @Override
    public Alumno findById(Long id){
        return alumnos.stream()
                .filter(alumno -> alumno.getId().equals(id))
                .findFirst().orElse(null);
    }

    @Override
    public List<Alumno> findByName(String palabra){
        List<Alumno> listaAlumnos = new ArrayList<>();
        for (Alumno a : alumnos){
            if (a.getNombre().contains(palabra)){
                listaAlumnos.add(a);
            }
        }
        return listaAlumnos;

        /*return alumnos.stream()
                .filter(alumno -> alumno.getNombre().contains(palabra))
                .collect(Collectors.toList());*/
    }

    @Override
    public Alumno findByUser(String usuario){
        return alumnos.stream()
                .filter(alumno -> alumno.getNombreUsuario().equals(usuario))
                .findFirst().orElse(null);
    }

    @Override
    public Alumno save(Alumno alumno){
        for (int i = 0; i < alumnos.size(); i++){
            if (alumnos.get(i).getId().equals(alumno.getId())){
                alumno.setActivo(alumnos.get(i).isActivo());
                alumnos.set(i, alumno);
                return alumno;
            }
        }
        alumno.setId(++siguienteId);
        alumnos.add(alumno);
        return alumno;
    }

    @Override
    public Alumno delete(Alumno alumno){
        for (Alumno a : alumnos){
            if (a.getId().equals(alumno.getId())){
                alumnos.remove(alumno);
                return alumno;
            }
        }
        return null;
    }

    @Override
    public Boolean changeStatus(Alumno alumno, boolean aux){
        if (aux){
            if(!alumno.isActivo()){
                alumno.setActivo(true);
            } else {
                return false;
            }
        } else {
            if (alumno.isActivo()){
                alumno.setActivo(false);
            } else {
                return false;
            }
        }
        for (int i = 0; i < alumnos.size(); i++){
            if (alumnos.get(i).getId().equals(alumno.getId())){
                alumnos.set(i, alumno);
                return true;
            }
        }
        return null;
    }
}
