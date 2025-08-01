package ar.edu.unahur.po2.hotel;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;

public class ReservaTest {

    // 2. Realizar una Reserva en una Habitación Estándar Disponible
    @Test
    public void testRealizarReservaDisponible() {
        Hotel hotel = new Hotel();
        Cliente cliente = new Cliente("Juan Perez", "12345678");
        hotel.agregarHabitacionEstandar(101, 2, 1500, true, true, true, true);
        Habitacion habitacion = hotel.buscarHabitacion(101);

        hotel.realizarReserva(habitacion, cliente, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20));

        Reserva reserva = hotel.consultarReservas(LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20)).get(0);
        assertNotNull(reserva);
        assertEquals(cliente, reserva.getCliente());
        assertEquals(habitacion, reserva.getHabitacion());
    }

    // 3. Cancelar una Reserva
    @Test
    public void testCancelarReserva() {
        Hotel hotel = new Hotel();
        Cliente cliente = new Cliente("Juan Perez", "12345678");
        hotel.agregarHabitacionEstandar(101, 2, 1500, true, true, true, true);
        Habitacion habitacion = hotel.buscarHabitacion(101);

        hotel.realizarReserva(habitacion, cliente, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20));
        
        // Obtener el número de reserva
        Reserva reserva = hotel.consultarReservas(LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20)).get(0);
        int numeroReserva = reserva.getNumeroReserva();

        // Cancelar la reserva usando el número de reserva
        hotel.cancelarReserva(numeroReserva);

        // Verificar que la reserva fue cancelada
        assertTrue(hotel.consultarReservas(LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20)).isEmpty());

        // Verificar que la habitación está disponible nuevamente
        assertTrue(habitacion.isDisponible());
    }

    // 4. Intentar Reservar una Habitación Inexistente
    @Test(expected = HabitacionInexistenteException.class)
    public void testReservarHabitacionInexistente() {
        Hotel hotel = new Hotel();
        hotel.buscarHabitacion(999); // Esto debe lanzar la excepción
    }



 // 5. Intentar Reservar una Habitación ya Ocupada
    @Test(expected = HabitacionOcupadaException.class)
    public void testReservarHabitacionOcupada() {
        Hotel hotel = new Hotel();
        Cliente cliente1 = new Cliente("Juan Perez", "12345678");
        Cliente cliente2 = new Cliente("Ana Gomez", "87654321");

        hotel.agregarHabitacionEstandar(101, 2, 1500, true, true, true, true);
        Habitacion habitacion = hotel.buscarHabitacion(101);

        hotel.realizarReserva(habitacion, cliente1, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20));

        // Esto debe lanzar la excepción porque las fechas se superponen
        hotel.realizarReserva(habitacion, cliente2, LocalDate.of(2024, 11, 16), LocalDate.of(2024, 11, 18));
    }

}
