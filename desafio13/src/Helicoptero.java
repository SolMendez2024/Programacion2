public class Helicoptero extends VehiculoAereo {
    public Helicoptero(String nombre) {
        super(nombre);
    }

    @Override
    public void despegar() {
        System.out.println("El helicóptero " + nombre + " está despegando en vertical.");
    }
}

