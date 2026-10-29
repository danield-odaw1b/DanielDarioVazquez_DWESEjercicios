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




