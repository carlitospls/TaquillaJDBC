package es.daw.taquillajdbc.exception;

public class ConciertoCelebradoException extends RuntimeException {
    public ConciertoCelebradoException(String artista) {
        super("El concierto de "+ artista + " ya se ha celebrado");
    }
}
