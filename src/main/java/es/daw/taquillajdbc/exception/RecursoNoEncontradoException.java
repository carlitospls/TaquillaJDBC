package es.daw.taquillajdbc.exception;

/** Se pide un concierto o una sala que no existe. */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
