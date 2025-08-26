/**
 * Clase abstracta Vehiculo.
 * Representa un competidor en la carrera.
 */
public abstract class Vehiculo {
    protected String nombre;
    protected int distanciaRecorrida;

    public Vehiculo(String nombre) {
        this.nombre = nombre;
        this.distanciaRecorrida = 0;
    }

    // Método abstracto: cada tipo de vehículo avanza de forma distinta
    public abstract void avanzar();

    public String getNombre() {
        return nombre;
    }

    public int getDistanciaRecorrida() {
        return distanciaRecorrida;
    }
}
