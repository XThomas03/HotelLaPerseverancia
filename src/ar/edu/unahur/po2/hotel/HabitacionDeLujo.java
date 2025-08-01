package ar.edu.unahur.po2.hotel;

public class HabitacionDeLujo extends Habitacion {
    public HabitacionDeLujo(Integer numero, Integer capacidad) {
        super(numero, capacidad, 450.0);
    }

    @Override
    public String descripcion() {
        return "Habitación de Lujo con capacidad para " + capacidad + " personas.";
    }
}
