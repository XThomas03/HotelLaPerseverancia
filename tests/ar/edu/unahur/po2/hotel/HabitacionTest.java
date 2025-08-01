package ar.edu.unahur.po2.hotel;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;

public class HabitacionTest {

    // 1. Agregar una Habitación Estándar al Sistema
    @Test
    public void testAgregarHabitacionEstandar() {
        Hotel hotel = new Hotel();
        hotel.agregarHabitacionEstandar(101, 2, 1500, true, true, true, true);

        Habitacion habitacion = hotel.buscarHabitacion(101);
        assertNotNull(habitacion);
        assertEquals(Integer.valueOf(101), habitacion.getNumero()); 
        assertEquals(2, habitacion.getCapacidad());
        assertEquals(1500, habitacion.getPrecioPorNoche(), 0.0);
    }

    // 6. Agregar una Suite al Sistema y Realizar una Reserva
    @Test
    public void testAgregarSuiteYRealizarReserva() {
        Hotel hotel = new Hotel();
        Cliente cliente = new Cliente("Juan Perez", "12345678");

        Suite suite = new Suite(201, 4, 5000, 3, true, true, true);  // Agregar una suite
        hotel.agregarHabitacion(suite);

        hotel.realizarReserva(suite, cliente, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20));

        Reserva reserva = hotel.consultarReservas(LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20)).get(0);
        assertNotNull(reserva);
        assertEquals(suite, reserva.getHabitacion());
    }
}
