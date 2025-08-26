/**
 * Simulación de una carrera con Vehiculos (Autos y Motos).
 * Se realizan 5 rondas y se determina el ganador.
 */
public class Carrera {
    public static void main(String[] args) {
        // Arreglo polimórfico con competidores
        Vehiculo[] competidores = {
            new Auto("Relámpago McQueen"),
            new Moto("MotoGP"),
            new Auto("El Trueno"),
            new Moto("Rayo sobre ruedas")
        };

        System.out.println("🏁 ¡Comienza la carrera! 🏁\n");

        // 5 rondas
        for (int ronda = 1; ronda <= 5; ronda++) {
            System.out.println("=== Ronda " + ronda + " ===");
            for (Vehiculo v : competidores) {
                v.avanzar();
            }
            System.out.println();
        }

        // Determinar ganador
        Vehiculo ganador = competidores[0];
        for (Vehiculo v : competidores) {
            if (v.getDistanciaRecorrida() > ganador.getDistanciaRecorrida()) {
                ganador = v;
            }
        }

        // Mostrar resultado final
        System.out.println("🏆 El ganador es: " + ganador.getNombre() +
                           " con " + ganador.getDistanciaRecorrida() + " km recorridos.");
    }
}

