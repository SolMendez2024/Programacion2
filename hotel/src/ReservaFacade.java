import java.time.LocalDate;

/** fachada */
class ReservaFacade {
    private final DisponibilidadService disp = new DisponibilidadService();
    private final FacturacionService fact = new FacturacionService();
    private final NotificacionesService notif = new NotificacionesService();
    private final RegistroService reg = new RegistroService();

    public boolean reservar(String dni, String tipo, LocalDate in, LocalDate out, double descuento) {
        if (dni == null || dni.isBlank() || tipo == null || tipo.isBlank() || !in.isBefore(out)) {
            notif.enviarRechazo(dni, "datos inválidos");
            return false;
        }

        if (!disp.hay(tipo, in, out)) {
            notif.enviarRechazo(dni, "sin disponibilidad para " + tipo);
            return false;
        }

        double total = fact.calcular(tipo, in, out, descuento);

        disp.reservar(tipo);

        reg.guardar(dni, tipo, in, out, total);

        notif.enviarConfirmacion(dni, tipo, in, out, total);

        return true;
    }
}