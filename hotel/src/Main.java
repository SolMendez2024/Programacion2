import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ReservaFacade facade = new ReservaFacade();

        LocalDate hoy = LocalDate.now();

        // casos de prueba
        System.out.println("Reserva 1 (válida, sin descuento):");
        facade.reservar("4.321.123-4", "single", hoy.plusDays(1), hoy.plusDays(3), 0);   // ok

        System.out.println("\nReserva 2 (válida, con descuento 10%):");
        facade.reservar("5.555.555-5", "suite", hoy.plusDays(2), hoy.plusDays(5), 10);    // ok con descuento

        System.out.println("\nReserva 3 (sin stock):");
        facade.reservar("6.666.666-6", "suite", hoy.plusDays(2), hoy.plusDays(5), 0);    // sin stock

        System.out.println("\nReserva 4 (fechas inválidas):");
        facade.reservar("7.777.777-7", "double", hoy.plusDays(5), hoy.plusDays(2), 0);    // fechas inválidas
    }
}