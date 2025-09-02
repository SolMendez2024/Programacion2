# ***Consigna: sistema de reservas con patrón facade.***

## **Objetivo**

Diseñar y codificar una fachada (facade) que simplifique el uso de varios subsistemas de un mini sistema de reservas de hotel.

## **Contexto**

El hotel "playa sol" tiene estos subsistemas:

1. disponibilidad de habitaciones  
2. facturación y cálculo de precio  
3. notificaciones al cliente (email simulado por consola)

Hoy, cualquier módulo que quiera reservar debe conocer los 3 subsistemas y su orden de uso. queremos ocultar esa complejidad detrás de una interfaz única y clara.

## **Tarea**

1. modela los 3 subsistemas con clases separadas y métodos públicos mínimos coherentes.  
2. crea una clase `ReservaFacade` que coordine la operación de reservar:  
   * valida fechas y tipo de habitación  
   * consulta disponibilidad  
   * calcula precio final  
   * registra la reserva  
   * "envía" confirmación  
3. expone en la fachada un método único, por ejemplo:  
   * `boolean reservar(String dni, String tipo, LocalDate ingreso, LocalDate egreso)`  
4. escribe un programa de prueba que use solo la fachada para:  
   * hacer al menos 2 reservas válidas y 1 inválida (sin disponibilidad o fechas incorrectas)  
   * mostrar por consola el flujo de acciones

## **Restricciones**

* usa java (jdk 17+).  
* no expongas directamente los subsistemas desde `main`. toda interacción debe ir por la fachada.  
* valida casos límite: fechas invertidas, egreso igual a ingreso, tipo inexistente.

## **Entregables**

* diagrama simple (puede ser ascii o imagen) con: `Main -> ReservaFacade -> {Disponibilidad, Facturacion, Notificaciones, Registro}`  
* código fuente en una sola carpeta con instrucciones para compilar y ejecutar.  
* un breve readme explicando dónde aplicaste facade y por qué.

## **Criterios de evaluación (rúbrica breve)**

* corrección funcional (30%): casos válidos e inválidos se comportan como se espera.  
* diseño y encapsulamiento (35%): fachada oculta complejidad, dependencias bien dirigidas, bajo acoplamiento.  
* claridad del código (20%): nombres, comentarios breves, manejo de errores.  
* pruebas de uso desde `main` (15%): demuestran el objetivo del patrón.

## **Bonus opcionales**

* soporta descuentos por temporada o cupones a través de la fachada.  
* agrega otra notificación (por ejemplo, sms simulado) sin cambiar la interfaz de la fachada.

---

## **Esqueleto sugerido (java)**

import java.time.LocalDate;

import java.time.temporal.ChronoUnit;

import java.util.\*;

class DisponibilidadService {

    private final Map\<String, Integer\> stock \= new HashMap\<\>(Map.of("single", 2, "double", 2, "suite", 1));

    boolean hay(String tipo, LocalDate in, LocalDate out) {

        return stock.getOrDefault(tipo, 0\) \> 0 && in.isBefore(out);

    }

    void reservar(String tipo) { stock.put(tipo, stock.getOrDefault(tipo, 0\) \- 1); }

}

class FacturacionService {

    private final Map\<String, Double\> tarifa \= new HashMap\<\>(Map.of("single", 50.0, "double", 80.0, "suite", 150.0));

    double calcular(String tipo, LocalDate in, LocalDate out) {

        long noches \= Math.max(0, ChronoUnit.DAYS.between(in, out));

        return tarifa.getOrDefault(tipo, 0.0) \* noches;

    }

}

class NotificacionesService {

    void enviarConfirmacion(String dni, String tipo, LocalDate in, LocalDate out, double total) {

        System.out.println("\[email\] a " \+ dni \+ ": reserva confirmada " \+ tipo \+ " del " \+ in \+ " al " \+ out \+ ". total \= " \+ total);

    }

    void enviarRechazo(String dni, String motivo) {

        System.out.println("\[email\] a " \+ dni \+ ": reserva rechazada. motivo: " \+ motivo);

    }

}

class RegistroService {

    static class Reserva { String dni, tipo; LocalDate in, out; double total; }

    private final List\<Reserva\> reservas \= new ArrayList\<\>();

    void guardar(String dni, String tipo, LocalDate in, LocalDate out, double total) {

        Reserva r \= new Reserva(); r.dni \= dni; r.tipo \= tipo; r.in \= in; r.out \= out; r.total \= total;

        reservas.add(r);

    }

    List\<Reserva\> todas() { return Collections.unmodifiableList(reservas); }

}

/\*\* fachada \*/

class ReservaFacade {

    private final DisponibilidadService disp \= new DisponibilidadService();

    private final FacturacionService fact \= new FacturacionService();

    private final NotificacionesService notif \= new NotificacionesService();

    private final RegistroService reg \= new RegistroService();

    public boolean reservar(String dni, String tipo, LocalDate in, LocalDate out) {

        if (dni \== null || dni.isBlank() || tipo \== null || tipo.isBlank() || \!in.isBefore(out)) {

            notif.enviarRechazo(dni, "datos inválidos");

            return false;

        }

        if (\!disp.hay(tipo, in, out)) {

            notif.enviarRechazo(dni, "sin disponibilidad para " \+ tipo);

            return false;

        }

        double total \= fact.calcular(tipo, in, out);

        disp.reservar(tipo);

        reg.guardar(dni, tipo, in, out, total);

        notif.enviarConfirmacion(dni, tipo, in, out, total);

        return true;

    }

}

public class Main {

    public static void main(String\[\] args) {

        ReservaFacade facade \= new ReservaFacade();

        LocalDate hoy \= LocalDate.now();

        // casos de prueba

        facade.reservar("4.321.123-4", "single", hoy.plusDays(1), hoy.plusDays(3));   // ok

        facade.reservar("5.555.555-5", "suite", hoy.plusDays(2), hoy.plusDays(5));    // ok

        facade.reservar("6.666.666-6", "suite", hoy.plusDays(2), hoy.plusDays(5));    // posiblemente sin stock

        facade.reservar("7.777.777-7", "doble", hoy.plusDays(5), hoy.plusDays(2));    // fechas inválidas

    }

}

## **¿Cómo compilar y ejecutar?**

javac Main.java

java Main

Si querés, después armamos una versión con tests y diagrama uml más formal, pero con esto ya tienen todo para trabajar el patrón facade en una clase práctica.

