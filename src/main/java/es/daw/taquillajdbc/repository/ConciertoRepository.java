package es.daw.taquillajdbc.repository;

import es.daw.taquillajdbc.model.Concierto;

import java.util.List;
import java.util.Optional;

public interface ConciertoRepository extends GenericRepository<Concierto, Integer> {

    /** El código es la clave de negocio: el usuario identifica los conciertos por él. */
    Optional<Concierto> findByCodigo(String codigo);

    /** Cuántos conciertos tiene una sala. Lo usa SalaService antes de borrar. */
    int countBySalaId(Integer salaId);

}