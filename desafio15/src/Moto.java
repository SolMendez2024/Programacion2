import java.util.Random;

/**
 * Clase Moto: subclase de Vehiculo.
 * Avanza una distancia aleatoria entre 1 y 12 km por ronda.
 */
public class Moto extends Vehiculo {
    private Random random = new Random();

    public Moto(String nombre) {
        super(nombre);
    }

    @Override
    public void avanzar() {
        int avance = random.nextInt(12) + 1; // 1 a 12
        distanciaRecorrida += avance;
        System.out.printf("%-20s | Avanza %2d km | Total: %3d km%n", nombre + " (Moto)", avance, distanciaRecorrida);
    }
}
