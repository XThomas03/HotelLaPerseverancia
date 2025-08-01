package ar.edu.unahur.po2.hotel;

public class HabitacionEstandar extends Habitacion {
    private boolean tieneBalcon;
    private boolean tieneVista;
    private boolean incluyeDesayuno;
    private boolean tieneTvPorCable;

    public HabitacionEstandar(Integer numero, Integer capacidad, double precioPorNoche, 
                              Boolean tieneBalcon, Boolean tieneVista, 
                              Boolean incluyeDesayuno, Boolean tieneTvPorCable) {
        super(numero, capacidad, precioPorNoche);
        this.tieneBalcon = tieneBalcon;
        this.tieneVista = tieneVista;
        this.incluyeDesayuno = incluyeDesayuno;
        this.tieneTvPorCable = tieneTvPorCable;
    }

    public Boolean tieneBalcon() {
        return tieneBalcon;
    }

    public Boolean tieneVista() {
        return tieneVista;
    }

    public Boolean incluyeDesayuno() {
        return incluyeDesayuno;
    }

    public Boolean tieneTvPorCable() {
        return tieneTvPorCable;
    }

    @Override
    public String descripcion() {
        String descripcion = "Habitación Estándar con capacidad para " + capacidad + " personas.";
        descripcion += tieneBalcon ? " Tiene balcón." : "";
        descripcion += tieneVista ? " Tiene vista." : "";
        descripcion += incluyeDesayuno ? " Incluye desayuno." : "";
        descripcion += tieneTvPorCable ? " Incluye TV por cable." : "";
        return descripcion;
    }
}
