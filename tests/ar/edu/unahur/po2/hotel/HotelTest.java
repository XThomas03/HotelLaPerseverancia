package ar.edu.unahur.po2.hotel;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;

public class HotelTest {

    // 7. Consultar reservas por rango de fechas
    @Test
    public void testConsultarReservasPorRangoFechas() {
        Hotel hotel = new Hotel();
        Cliente cliente = new Cliente("Juan Perez", "12345678");

        hotel.agregarHabitacionEstandar(101, 2, 1500, true, true, true, true);
        Habitacion habitacion = hotel.buscarHabitacion(101);

        hotel.realizarReserva(habitacion, cliente, LocalDate.of(2024, 11, 15), LocalDate.of(2024, 11, 20));
        hotel.realizarReserva(habitacion, cliente, LocalDate.of(2024, 11, 21), LocalDate.of(2024, 11, 25));
        hotel.realizarReserva(habitacion, cliente, LocalDate.of(2024, 12, 1), LocalDate.of(2024, 12, 5));

        // Consultar el rango de fechas que debe devolver solo la primera reserva
        var reservas = hotel.consultarReservas(LocalDate.of(2024, 11, 10), LocalDate.of(2024, 11, 20));
        
        assertEquals(1, reservas.size());
    }
}
