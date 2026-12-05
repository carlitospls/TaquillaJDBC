package es.daw.taquillajdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Fila de la tabla CONCIERTO.
 *
 * - id: clave técnica. Se usa internamente y no se publica.
 * - codigo: clave de negocio. Es lo que ve el usuario y lo que viaja en las URL.
 * - sala: objeto completo, no el INT de la columna sala_id.
 * - fecha: LocalDate, una fecha sin hora ni zona horaria,
 *   que es el equivalente en Java al tipo DATE de la base de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Concierto {

    private Integer id;
    private String codigo;
    private String artista;
    private Sala sala;
    private LocalDate fecha;
    private Integer entradas;
}
