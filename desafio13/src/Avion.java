public class Avion extends VehiculoAereo {
    private String nombre;

    public Avion(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void despegar() {
        System.out.println("El avión " + nombre + " despega con pista larga.");
    }
}
