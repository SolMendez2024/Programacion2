public class App {
    public static void main(String[] args) {
        // Arreglo polimórfico
        VehiculoAereo[] vehiculos = {
            new Avion("Boeing 747"),
            new Helicoptero("Apache"),
            new Avion("Airbus A320"),
            new Helicoptero("Black Hawk")
        };

        System.out.println("=== Orden de despegue ===");
        for (VehiculoAereo v : vehiculos) {
            v.despegar();
        }
    }
}
