-- Esquema de la protectora (MariaDB).
-- Lo ejecuta el contenedor la primera vez que se crea la base de datos
-- (carpeta /docker-entrypoint-initdb.d). No lo modifiques.
-- Si alguna vez lo cambias, recrea la base de datos con: docker compose down -v

CREATE TABLE especie (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre  VARCHAR(30) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE ficha (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    vacunado         BOOLEAN NOT NULL,
    esterilizado     BOOLEAN NOT NULL,
    ultima_revision  DATE
) ENGINE = InnoDB;

CREATE TABLE adoptante (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre    VARCHAR(80) NOT NULL,
    telefono  VARCHAR(15) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE voluntario (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre  VARCHAR(80) NOT NULL,
    email   VARCHAR(100) NOT NULL UNIQUE
) ENGINE = InnoDB;

CREATE TABLE animal (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre           VARCHAR(40) NOT NULL,
    sexo             VARCHAR(10) NOT NULL,
    anio_nacimiento  INT NOT NULL,
    fecha_ingreso    DATE NOT NULL,
    especie_id       BIGINT NOT NULL,
    ficha_id         BIGINT UNIQUE,
    adoptado_por     BIGINT,
    FOREIGN KEY (especie_id)   REFERENCES especie (id),
    FOREIGN KEY (ficha_id)     REFERENCES ficha (id),
    FOREIGN KEY (adoptado_por) REFERENCES adoptante (id)
) ENGINE = InnoDB;

CREATE TABLE animal_voluntario (
    animal_id      BIGINT NOT NULL,
    voluntario_id  BIGINT NOT NULL,
    PRIMARY KEY (animal_id, voluntario_id),
    FOREIGN KEY (animal_id)     REFERENCES animal (id),
    FOREIGN KEY (voluntario_id) REFERENCES voluntario (id)
) ENGINE = InnoDB;
