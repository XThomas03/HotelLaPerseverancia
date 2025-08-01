package ar.edu.unahur.po2.hotel;

import java.time.LocalDate;

public class Reserva {
    private static int contadorReservas = 0;  
    private int numeroReserva; 
    private Habitacion habitacion;
    private Cliente cliente; 
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Reserva(Habitacion habitacion, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin) {
        this.numeroReserva = ++contadorReservas; 
        this.habitacion = habitacion;
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public int getNumeroReserva() {
        return numeroReserva;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public Double calcularPrecio() {
        long dias = java.time.temporal.ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        return dias * habitacion.getPrecioPorNoche();
    }
}
