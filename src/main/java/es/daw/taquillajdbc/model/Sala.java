package es.daw.taquillajdbc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Fila de la tabla SALA.
 * POJO sin anotaciones: ni de persistencia ni de validación.
 * Las validaciones del formulario están en SalaDto.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sala {

    private Integer id;
    private String nombre;
}