package ar.edu.unahur.po2.hotel;

public class HabitacionInexistenteException extends RuntimeException {
    private static final long serialVersionUID = 1L; 

    public HabitacionInexistenteException(String mensaje) {
        super(mensaje);
    }
}
