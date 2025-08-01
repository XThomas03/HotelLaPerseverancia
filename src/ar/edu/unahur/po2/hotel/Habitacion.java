package ar.edu.unahur.po2.hotel;
import java.util.Objects;
public abstract class Habitacion {  
    private Integer numero;
    protected int capacidad; 
    private double precioPorNoche;
    private Boolean disponible = true;

    public Habitacion(Integer numero, int capacidad, double precioPorNoche) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
    }

    public Integer getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public Boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Habitacion that = (Habitacion) o;
        return Objects.equals(numero, that.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }


    public abstract String descripcion();
}
