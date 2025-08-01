package ar.edu.unahur.po2.hotel;

public class HabitacionOcupadaException extends RuntimeException {
    private static final long serialVersionUID = 1L; 

    public HabitacionOcupadaException(String mensaje) {
        super(mensaje);
    }
}
