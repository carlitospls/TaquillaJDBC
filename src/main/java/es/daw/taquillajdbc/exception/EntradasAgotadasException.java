package es.daw.taquillajdbc.exception;

public class EntradasAgotadasException extends RuntimeException {
    public EntradasAgotadasException(String artista) {
        super("No quedan entradas para "+ artista);
    }
}
