import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

class FacturacionService {
    private final Map<String, Double> tarifa = new HashMap<>(Map.of("single", 50.0, "double", 80.0, "suite", 150.0));

    double calcular(String tipo, LocalDate in, LocalDate out, double descuento) {
        long noches = Math.max(0, ChronoUnit.DAYS.between(in, out));
        double total = tarifa.getOrDefault(tipo, 0.0) * noches * (1 - descuento / 100);
        System.out.println("Precio calculado: " + total);
        return total;
    }
}