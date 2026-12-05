package es.daw.taquillajdbc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Datos de la sala entre la vista y el controlador.
 * El id viaja porque la sala no tiene clave de negocio: lo necesitan las URL
 * de edición y borrado y el value del select. Nunca se muestra como dato.
 */
@Data
@NoArgsConstructor
public class SalaDto {

    private Integer id;      // null = alta, con valor = edición

    @NotBlank(message = "{sala.nombre.obligatorio}")
    @Size(max = 100, message = "{sala.nombre.tamanio}")
    private String nombre;
}