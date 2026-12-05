package es.daw.taquillajdbc.exception;

/** Regla de negocio: no puede haber dos conciertos con el mismo código. */
public class CodigoDuplicadoException extends RuntimeException {

    public CodigoDuplicadoException(String codigo) {
        super("Ya existe un concierto con el código " + codigo);
    }
}