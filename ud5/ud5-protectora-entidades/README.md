# Protectora de animales

La base de datos de la protectora ya existe.
Es una MariaDB que se levanta con Docker y que se crea sola, con sus tablas y sus datos, la primera vez que arranca el contenedor.
Hibernate no crea nada: con `spring.jpa.hibernate.ddl-auto=validate` comprueba al arrancar que cada entidad encaja con su tabla, una vez que este anotada como entidad.
Si algo no encaja, **la aplicación no arranca** y el log dice qué falta.

Tu trabajo es completar las clases del paquete `model`, que están vacías, para que
encajen con las tablas de la base de datos.

## Puesta en marcha

1. Arranca los contenedores de la base de datos y Adminer:

   ```
   docker compose up -d
   ```

   La primera vez crea la base de datos con sus tablas y sus datos. 


2. Ejecuta `ProtectoraApplication` desde el IDE.
3.  Para ver las tablas creadas y lanzar SQL puedes hacer con el panel de Adminer en `http://localhost:8081
4. Abre `http://localhost:8080/comprobar` para ver qué partes de las entidades encajan ya según las vayas creando.


# RESPUESTA A LAS PREGUNTAS:
## 1. En la relación entre Animal y Voluntario, ¿qué clase es el lado propietario y qué consecuencia tiene
   eso para la tabla animal_voluntario? ¿Qué pasaría si escribieras la configuración de la tabla en las dos
   clases?
   Animal es la clase propietaria, ya que si borras un Voluntario, la fila intermedia se mantiene, pero si borras el animal,
   se borra esa fila concreta en la tabla animal_voluntario. Si escribes la configuración en ambas tablas te daría un error 
   cada vez que quisieses borrar alguna de las entidades, ya sea un animal o un voluntario.

## 2. Cuando a un animal con ficha le asignas ficha = null y se guarda, ¿qué sentencias SQL se ejecutan?
  ¿Qué quedaría en la tabla ficha si no hubieras configurado lo necesario para ello?
   
   

3. El sexo del animal es el enumerado Sexo en Java y la columna guarda texto. ¿Qué configuración
   necesita el atributo para que Hibernate lea y escriba MACHO y HEMBRA? ¿Qué ocurriría si no la pusieras?

4. ¿Qué ocurre al arrancar la aplicación si no indicas nada especial en el atributo edad? ¿Por qué? 


