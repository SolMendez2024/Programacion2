import java.time.LocalDate;

class NotificacionesService {
    void enviarConfirmacion(String dni, String tipo, LocalDate in, LocalDate out, double total) {
        System.out.println("Mail enviado");
        enviarSMS(dni, "Reserva confirmada: " + tipo + " del " + in + " al " + out + ". Total: " + total);
    }

    void enviarRechazo(String dni, String motivo) {
        System.out.println("Mail de rechazo enviado");
        enviarSMS(dni, "Reserva rechazada: " + motivo);
    }

    void enviarSMS(String dni, String mensaje) {
        System.out.println("SMS enviado: " + mensaje);
    }
}