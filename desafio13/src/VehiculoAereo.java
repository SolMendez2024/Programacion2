public abstract class VehiculoAereo {
    protected String nombre;

    public VehiculoAereo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void despegar();
}
