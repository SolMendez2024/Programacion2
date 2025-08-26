import java.util.Random;

/**
 * Clase Auto: subclase de Vehiculo.
 * Avanza una distancia aleatoria entre 1 y 10 km por ronda.
 */
public class Auto extends Vehiculo {
    private Random random = new Random();

    public Auto(String nombre) {
        super(nombre);
    }

    @Override
    public void avanzar() {
        int avance = random.nextInt(10) + 1; // 1 a 10
        distanciaRecorrida += avance;
        System.out.printf("%-20s | Avanza %2d km | Total: %3d km%n", nombre + " (Auto)", avance, distanciaRecorrida);
    }
}

