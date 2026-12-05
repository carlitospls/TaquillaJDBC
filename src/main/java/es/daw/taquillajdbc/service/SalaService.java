package es.daw.taquillajdbc.service;

import es.daw.taquillajdbc.exception.RecursoNoEncontradoException;
import es.daw.taquillajdbc.model.Sala;
import es.daw.taquillajdbc.repository.SalaRepository;
import es.daw.taquillajdbc.repository.ConciertoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {

    private final SalaRepository salaRepository;
    private final ConciertoRepository conciertoRepository;


    public List<Sala> listar() {
        return salaRepository.findAll();
    }

    public Sala buscarPorId(Integer id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la sala indicada"));
    }

    public Sala crear(Sala sala) {
        sala.setNombre(sala.getNombre().trim());
        salaRepository.save(sala);
        return sala;
    }

    public Sala actualizar(Sala sala) {
        buscarPorId(sala.getId());
        sala.setNombre(sala.getNombre().trim());
        salaRepository.update(sala);
        return sala;
    }

    /**
     * Borra la sala y devuelve cuántos conciertos tenía.
     * Los conciertos NO se borran aquí: lo hace la BD por el ON DELETE CASCADE.
     * Por eso hay que contarlos antes: después ya no existen.
     */
    public int borrar(Integer id) {
        buscarPorId(id);
        int numConciertos = conciertoRepository.countBySalaId(id);
        salaRepository.delete(id);
        return numConciertos;
    }
}