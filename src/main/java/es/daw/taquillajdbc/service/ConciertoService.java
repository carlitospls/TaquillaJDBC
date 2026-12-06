package es.daw.taquillajdbc.service;

import es.daw.taquillajdbc.exception.CodigoDuplicadoException;
import es.daw.taquillajdbc.exception.ConciertoCelebradoException;
import es.daw.taquillajdbc.exception.EntradasAgotadasException;
import es.daw.taquillajdbc.exception.RecursoNoEncontradoException;
import es.daw.taquillajdbc.model.Sala;
import es.daw.taquillajdbc.model.Concierto;
import es.daw.taquillajdbc.repository.SalaRepository;
import es.daw.taquillajdbc.repository.ConciertoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.TemporalAccessor;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConciertoService {

    private final ConciertoRepository conciertoRepository;
    private final SalaRepository salaRepository;



    /** Todos los filtros son opcionales: si llega null, ese filtro no se aplica. */
    public List<Concierto> buscar(Integer salaId, Integer anioDesde, Integer anioHasta, String artista, boolean soloProximos, Integer mostrar, String orden) {

        LocalDate fechaProxima = LocalDate.now();

        if(mostrar == null){
            mostrar = conciertoRepository.findAll().size();
        }

        Comparator<Concierto> comparador;
        if("artista".equalsIgnoreCase(orden)){
            comparador = Comparator.comparing(Concierto::getArtista);
        } else if  ("sala".equalsIgnoreCase(orden)) {
            comparador = Comparator.comparing((Concierto c) -> c.getSala().getNombre()).thenComparing(Concierto::getFecha);
        }
        else {
            comparador = Comparator.comparing(Concierto::getFecha).reversed().thenComparing(Concierto::getArtista);
        }

        return conciertoRepository.findAll().stream()
                .filter(c -> salaId == null || c.getSala().getId().equals(salaId))
                .filter(c -> anioDesde == null || c.getFecha().getYear() >= anioDesde)
                .filter(c -> anioHasta == null || c.getFecha().getYear() <= anioHasta)
                .filter(c -> artista == null || artista.isBlank()
                        || c.getArtista().toLowerCase().contains(artista.toLowerCase()))
                .filter(c -> !soloProximos || c.getFecha().isAfter(fechaProxima))
                .sorted(comparador).limit(mostrar).toList();

    }

    public Concierto buscarPorCodigo(String codigo) {
        return conciertoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el concierto con código " + codigo));
    }

    public Concierto crear(Concierto concierto) {
        // Regla de negocio: el código no se puede repetir
        if (conciertoRepository.findByCodigo(concierto.getCodigo()).isPresent()) {
            throw new CodigoDuplicadoException(concierto.getCodigo());
        }
        prepararParaGuardar(concierto);
        conciertoRepository.save(concierto);
        return concierto;
    }

    /**
     * El concierto llega del mapper sin id, porque el DTO no lo lleva.
     * Lo localizamos por código para recuperar su id, que es lo que usa el repositorio.
     */
    public Concierto actualizar(Concierto concierto) {
        Concierto existente = buscarPorCodigo(concierto.getCodigo());
        concierto.setId(existente.getId());
        prepararParaGuardar(concierto);
        conciertoRepository.update(concierto);
        return concierto;
    }

    public void borrar(String codigo) {
        Concierto concierto = buscarPorCodigo(codigo);
        conciertoRepository.delete(concierto.getId());
    }

    public Concierto vender(String codigo) {
        Concierto concierto = buscarPorCodigo(codigo);

        LocalDate fechaHoy = LocalDate.now();

        if (concierto.getEntradas() == 0) {
            throw new EntradasAgotadasException(concierto.getArtista());
        }
        if (concierto.getFecha().isBefore(fechaHoy)){
            throw new ConciertoCelebradoException(concierto.getArtista());
        }

        concierto.setEntradas(concierto.getEntradas() - 1);
        conciertoRepository.update(concierto);

        return concierto;
    }

    // Reglas comunes a crear y actualizar
    private void prepararParaGuardar(Concierto concierto) {
        concierto.setArtista(concierto.getArtista().trim());

        // Regla de negocio: la sala tiene que existir
        Integer salaId = concierto.getSala().getId();
        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la sala indicada"));
        concierto.setSala(sala);   // ahora lleva también el nombre
    }


}