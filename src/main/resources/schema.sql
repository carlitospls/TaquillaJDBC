-- Se borran en orden inverso a las dependencias (primero la tabla "hija")
DROP TABLE IF EXISTS concierto;
DROP TABLE IF EXISTS sala;

-- Tabla "padre": lado 1 de la relación
CREATE TABLE sala (
                      id     INT          AUTO_INCREMENT PRIMARY KEY,
                      nombre VARCHAR(100) NOT NULL
);

-- Tabla "hija": lado N de la relación (cada concierto se celebra en UNA sala)
CREATE TABLE concierto (
                           id      INT          AUTO_INCREMENT PRIMARY KEY,  -- clave técnica: no se publica
                           codigo  VARCHAR(8)   NOT NULL,                    -- clave de negocio: CON-0000
                           artista VARCHAR(100) NOT NULL,
                           sala_id INT          NOT NULL,
                           fecha   DATE         NOT NULL,
                           entradas INT         NOT NULL,
                           CONSTRAINT uq_concierto_codigo UNIQUE (codigo),
    -- ON DELETE CASCADE: al borrar una sala, la BD borra también sus conciertos.
    -- Sin esta cláusula, el DELETE de una sala con conciertos daría un error de integridad.
                           CONSTRAINT fk_concierto_sala
                               FOREIGN KEY (sala_id) REFERENCES sala (id) ON DELETE CASCADE
);
