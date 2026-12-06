package es.daw.taquillajdbc.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Datos del concierto entre la vista y el controlador.
 *
 * - No lleva id: el id del concierto no se publica nunca.
 * - edicion: false = alta, true = edición. Viaja oculto en el formulario.
 * - salaId: lo que envía el select.
 * - salaNombre: solo para mostrar en el listado.
 */
@Data
@NoArgsConstructor
public class ConciertoDto {

    // Con @NotNull + @Pattern, un campo vacío da un único error.
    // Con @NotBlank + @Pattern saldrían dos errores a la vez.
    @NotNull(message = "{concierto.codigo.formato}")
    @Pattern(regexp = "CON-\\d{4}", message = "{concierto.codigo.formato}")
    private String codigo;

    private boolean edicion;

    @NotBlank(message = "{concierto.artista.obligatorio}")
    @Size(max = 100, message = "{concierto.artista.tamanio}")
    private String artista;

    @NotNull(message = "{concierto.sala.obligatoria}")
    private Integer salaId;

    private String salaNombre;

    // El navegador envía la fecha como 2026-11-03.
    // @DateTimeFormat le indica a Spring ese formato, tanto al recibir el dato
    // como al escribirlo en el <input type="date"> al editar.
    // Sin @PastOrPresent: un concierto puede ser futuro.
    @NotNull(message = "{concierto.fecha.obligatoria}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    @NotNull(message = "El número de entradas es obligatorio")
    @Min(value = 0, message = "Debe estar entre 0 y 500")
    @Max(value = 500, message = "Debe estar entre 0 y 500")
    private Integer entradas;
}
