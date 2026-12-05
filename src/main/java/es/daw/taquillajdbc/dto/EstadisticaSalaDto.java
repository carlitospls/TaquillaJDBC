package es.daw.taquillajdbc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Fila del informe de estadísticas: resultado de una consulta, no una entidad. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadisticaSalaDto {

    private Integer id;          // para enlazar con el listado de conciertos de la sala
    private String nombre;
    private int numConciertos;
    private int totalEntradas;
}
