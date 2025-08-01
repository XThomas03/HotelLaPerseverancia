package ar.edu.unahur.po2.hotel;

public class ReservaNoEncontradaException extends RuntimeException {
    private static final long serialVersionUID = 1L;  // Agrega esta línea

    public ReservaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
