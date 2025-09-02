import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class RegistroService {
    static class Reserva {
        String dni, tipo;
        LocalDate in, out;
        double total;
    }

    private final List<Reserva> reservas = new ArrayList<>();

    void guardar(String dni, String tipo, LocalDate in, LocalDate out, double total) {
        Reserva r = new Reserva();
        r.dni = dni;
        r.tipo = tipo;
        r.in = in;
        r.out = out;
        r.total = total;
        reservas.add(r);
        System.out.println("Reserva guardada");
    }

    List<Reserva> todas() {
        return Collections.unmodifiableList(reservas);
    }
}