package ar.edu.unahur.po2.hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hotel {
    private Map<Integer, Habitacion> habitaciones = new HashMap<>();
    
    private Map<Habitacion, List<Reserva>> reservasPorHabitacion = new HashMap<>();

  
    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.put(habitacion.getNumero(), habitacion);
    }

    
    public void agregarHabitacionEstandar(int numero, int capacidad, double precioPorNoche, 
                                          boolean tieneBalcon, boolean tieneVista, 
                                          boolean incluyeDesayuno, boolean tieneTvPorCable) {
        HabitacionEstandar habitacionEstandar = new HabitacionEstandar(
            numero, capacidad, precioPorNoche, tieneBalcon, tieneVista, incluyeDesayuno, tieneTvPorCable
        );
        habitaciones.put(numero, habitacionEstandar); 
    }

   
    public Habitacion buscarHabitacion(Integer numero) {
        Habitacion habitacion = habitaciones.get(numero);
        if (habitacion == null) {
            throw new HabitacionInexistenteException("La habitación con número " + numero + " no existe.");
        }
        return habitacion;
    }



    public void realizarReserva(Habitacion habitacion, Cliente cliente, LocalDate inicio, LocalDate fin) {
        List<Reserva> reservasHabitacion = reservasPorHabitacion.getOrDefault(habitacion, new ArrayList<>());

        boolean ocupada = reservasHabitacion.stream().anyMatch(r -> 
            r.getFechaInicio().isBefore(fin) && r.getFechaFin().isAfter(inicio)
        );

        if (ocupada) {
            throw new HabitacionOcupadaException("La habitación está ocupada en las fechas seleccionadas.");
        }

        reservasHabitacion.add(new Reserva(habitacion, cliente, inicio, fin));
        reservasPorHabitacion.put(habitacion, reservasHabitacion);
    }


    public void cancelarReserva(int numeroReserva) {
        for (List<Reserva> reservas : reservasPorHabitacion.values()) {
            for (Reserva reserva : reservas) {
                if (reserva.getNumeroReserva() == numeroReserva) {
                    reservas.remove(reserva);

                    if (reservas.isEmpty()) {
                        reservasPorHabitacion.entrySet().removeIf(entry -> entry.getKey().equals(reserva.getHabitacion()));
                    }

                    reserva.getHabitacion().setDisponible(true);
                    return;
                }
            }
        }
        throw new ReservaNoEncontradaException("La reserva con número " + numeroReserva + " no fue encontrada.");
    }


  
    public List<Reserva> consultarReservas(LocalDate inicio, LocalDate fin) {
        List<Reserva> reservasEnRango = new ArrayList<>();

        for (List<Reserva> reservas : reservasPorHabitacion.values()) {
            reservasEnRango.addAll(
                reservas.stream()
                        .filter(r -> !r.getFechaInicio().isAfter(fin) && !r.getFechaFin().isBefore(inicio))
                        .toList()
            );
        }

        return reservasEnRango;
    }
}
