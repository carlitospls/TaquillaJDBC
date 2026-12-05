package es.daw.taquillajdbc.mapper;

import es.daw.taquillajdbc.dto.ConciertoDto;
import es.daw.taquillajdbc.model.Sala;
import es.daw.taquillajdbc.model.Concierto;
import org.springframework.stereotype.Component;

/** Convierte entre ConciertoDto y Concierto. Solo convierte: no usa servicios ni repositorios. */
@Component
public class ConciertoMapper {

    /** Un concierto que viene de la BD ya existe: si se abre su formulario, es una edición. */
    public ConciertoDto toDto(Concierto concierto) {
        ConciertoDto dto = new ConciertoDto();
        dto.setCodigo(concierto.getCodigo());
        dto.setEdicion(true);
        dto.setArtista(concierto.getArtista());
        dto.setSalaId(concierto.getSala().getId());
        dto.setSalaNombre(concierto.getSala().getNombre());
        dto.setFecha(concierto.getFecha());
        dto.setEntradas(concierto.getEntradas());
        return dto;
    }

    /**
     * El Concierto resultante no está completo:
     * - id es null, porque el DTO no lo lleva.
     * - La sala solo lleva su id.
     * ConciertoService se encarga de completarlo.
     */
    public Concierto toModelEntity(ConciertoDto dto) {
        Sala sala = new Sala(dto.getSalaId(), null);
        return new Concierto(null, dto.getCodigo(), dto.getArtista(), sala, dto.getFecha(), dto.getEntradas());
    }
}
