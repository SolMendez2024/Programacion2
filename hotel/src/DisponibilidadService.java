import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

class DisponibilidadService {
    private final Map<String, Integer> stock = new HashMap<>(Map.of("single", 2, "double", 2, "suite", 1));

    boolean hay(String tipo, LocalDate in, LocalDate out) {
        boolean disponible = stock.getOrDefault(tipo, 0) > 0 && in.isBefore(out);
        System.out.println("Disponibilidad verificada");
        return disponible;
    }

    void reservar(String tipo) {
        stock.put(tipo, stock.getOrDefault(tipo, 0) - 1);
        System.out.println("Habitación reservada");
    }
}