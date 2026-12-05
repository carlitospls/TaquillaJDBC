package es.daw.taquillajdbc.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Filtros del listado de conciertos. Todos son opcionales. */
@Data
@NoArgsConstructor
public class FiltroConciertosDto {

    private Integer salaId;

    @Min(value = 2000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioDesde;

    @Min(value = 2000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioHasta;

    private String artista;

    private boolean soloProximos;

    @Min(value = 1, message = "Debe estar entre 1 y 20")
    @Max(value = 20, message = "Debe estar entre 1 y 20")
    private Integer mostrar;

    private String orden;




}
