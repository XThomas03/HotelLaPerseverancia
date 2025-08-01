package ar.edu.unahur.po2.hotel;

public class Suite extends Habitacion {
    private boolean tieneJacuzzi;
    private boolean servicioDeMayordomo;
    private boolean zonaDeEstar;
    private int numeroDeHabitaciones;


    public Suite(Integer numero, int capacidad, double precioPorNoche, int numeroDeHabitaciones,
                 boolean tieneJacuzzi, boolean servicioDeMayordomo, boolean zonaDeEstar) {
        super(numero, capacidad, precioPorNoche);
        this.numeroDeHabitaciones = numeroDeHabitaciones;
        this.tieneJacuzzi = tieneJacuzzi;
        this.servicioDeMayordomo = servicioDeMayordomo;
        this.zonaDeEstar = zonaDeEstar;
    }

    @Override
    public String descripcion() {
        return "Suite exclusiva con jacuzzi, zona de estar y servicio de mayordomo.";
    }

    public boolean tieneJacuzzi() {
        return tieneJacuzzi;
    }

    public boolean tieneServicioDeMayordomo() {
        return servicioDeMayordomo;
    }

    public boolean tieneZonaDeEstar() {
        return zonaDeEstar;
    }

    public int getNumeroDeHabitaciones() {
        return numeroDeHabitaciones;
    }
}
