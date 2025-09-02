# Arquitectura del Sistema de Reservas con Patrón Facade

## Introducción

Este documento describe la arquitectura del sistema de reservas de hotel "Playa Sol" implementado utilizando el patrón de diseño Facade. El objetivo es simplificar la interacción con múltiples subsistemas a través de una interfaz única, ocultando la complejidad interna y promoviendo un bajo acoplamiento.

El patrón Facade se aplica en `ReservaFacade`, que coordina los subsistemas: Disponibilidad, Facturación, Notificaciones y Registro. Todos los métodos públicos imprimirán sus resultados por terminal de manera simple, como "Mail enviado" para notificaciones.

## Visión General de la Arquitectura

- **Subsistemas**:
  - `DisponibilidadService`: Gestiona el stock de habitaciones y verifica disponibilidad.
  - `FacturacionService`: Calcula el precio total basado en tipo de habitación y fechas.
  - `NotificacionesService`: Envía confirmaciones o rechazos por "email" (simulado por consola).
  - `RegistroService`: Almacena las reservas realizadas.

- **Facade**: `ReservaFacade` expone un método único `reservar(String dni, String tipo, LocalDate ingreso, LocalDate egreso)` que valida, coordina y ejecuta la reserva.

- **Cliente**: `Main` utiliza solo la Facade para realizar reservas, sin acceder directamente a los subsistemas.

## Diagramas UML

### Diagrama de Caso de Uso
```mermaid
graph TD
    A[Cliente] --> B[Reservar Habitación]
    B --> C[Sistema de Reservas]
    C --> D[Verificar Disponibilidad]
    C --> E[Calcular Precio]
    C --> F[Enviar Notificación]
    C --> G[Registrar Reserva]
```

### Diagrama de Clases
```mermaid
classDiagram
    class ReservaFacade {
        +reservar(String dni, String tipo, LocalDate ingreso, LocalDate egreso, double descuento): boolean
    }
    class DisponibilidadService {
        +hay(String tipo, LocalDate in, LocalDate out): boolean
        +reservar(String tipo): void
    }
    class FacturacionService {
        +calcular(String tipo, LocalDate in, LocalDate out, double descuento): double
    }
    class NotificacionesService {
        +enviarConfirmacion(String dni, String tipo, LocalDate in, LocalDate out, double total): void
        +enviarRechazo(String dni, String motivo): void
        +enviarSMS(String dni, String mensaje): void
    }
    class RegistroService {
        +guardar(String dni, String tipo, LocalDate in, LocalDate out, double total): void
        +todas(): List<Reserva>
    }
    class Reserva {
        +String dni
        +String tipo
        +LocalDate in
        +LocalDate out
        +double total
    }
    ReservaFacade --> DisponibilidadService
    ReservaFacade --> FacturacionService
    ReservaFacade --> NotificacionesService
    ReservaFacade --> RegistroService
    RegistroService --> Reserva
```

### Diagrama de Secuencia (Caso Válido)
```mermaid
sequenceDiagram
    participant Main
    participant ReservaFacade
    participant DisponibilidadService
    participant FacturacionService
    participant NotificacionesService
    participant RegistroService

    Main->>ReservaFacade: reservar(dni, tipo, in, out)
    ReservaFacade->>DisponibilidadService: hay(tipo, in, out)
    DisponibilidadService-->>ReservaFacade: true
    ReservaFacade->>FacturacionService: calcular(tipo, in, out)
    FacturacionService-->>ReservaFacade: total
    ReservaFacade->>DisponibilidadService: reservar(tipo)
    ReservaFacade->>RegistroService: guardar(dni, tipo, in, out, total)
    ReservaFacade->>NotificacionesService: enviarConfirmacion(dni, tipo, in, out, total)
    NotificacionesService-->>ReservaFacade: void
    ReservaFacade-->>Main: true
```

Para casos inválidos, el flujo se detiene en la validación inicial o en disponibilidad, llamando a `enviarRechazo`.

## Hitos de Desarrollo

### Hito 1: Diseño de Arquitectura
- **Objetivo**: Definir la estructura general y diagramas.
- **Actividades**:
  - Identificar subsistemas y sus responsabilidades.
  - Diseñar la interfaz de `ReservaFacade`.
  - Crear diagramas UML (Caso de Uso, Clases, Secuencia).
  - Documentar validaciones (fechas, tipos de habitación).
- **Entregables**: Este documento `arquitectura.md` con diagramas.
- **Criterios de Éxito**: Diagramas claros y completos, arquitectura validada contra requisitos.

### Hito 2: Implementación de Subsistemas
- **Objetivo**: Codificar los servicios individuales con impresiones por terminal.
- **Actividades**:
  - Implementar `DisponibilidadService` (métodos `hay` y `reservar` con prints como "Disponibilidad verificada").
  - Implementar `FacturacionService` (método `calcular` con print como "Precio calculado: 150.0").
  - Implementar `NotificacionesService` (métodos con prints simplificados: "Mail enviado" para confirmación, "Mail de rechazo enviado" para rechazo).
  - Implementar `RegistroService` (método `guardar` con print "Reserva guardada").
- **Entregables**: Clases de servicios en `src/`.
- **Criterios de Éxito**: Métodos compilan sin errores, prints correctos.

### Hito 3: Implementación de Facade y Main
- **Objetivo**: Integrar subsistemas en Facade y crear pruebas.
- **Actividades**:
  - Implementar `ReservaFacade` con coordinación y validaciones.
  - Implementar `Main` con al menos 2 reservas válidas y 1 inválida.
  - Asegurar que solo se use Facade desde `Main`.
- **Entregables**: `ReservaFacade.java` y `Main.java` en `src/`.
- **Criterios de Éxito**: Código compila, flujo de reserva funciona correctamente.

### Hito 4: Validación y Pruebas
- **Objetivo**: Verificar funcionalidad completa.
- **Actividades**:
  - Ejecutar pruebas y verificar prints por terminal.
  - Probar casos límite (fechas invertidas, sin stock, tipo inexistente).
  - Ajustar prints para cumplir con "resultado y nada más".
  - Compilar y ejecutar: `javac *.java` y `java Main`.
- **Entregables**: Código funcional, salida por consola validada.
- **Criterios de Éxito**: Todos los casos pasan, prints simples y correctos.

### Hito 5: Implementación de Funcionalidades Opcionales
- **Objetivo**: Agregar características bonus sin cambiar la interfaz principal.
- **Actividades**:
  - Soporte para descuentos por temporada o cupones (parámetro opcional en `reservar`).
  - Agregar notificación SMS simulada en `NotificacionesService`.
  - Actualizar diagramas UML si es necesario.
  - Probar nuevas funcionalidades.
- **Entregables**: Código actualizado con bonus, diagramas revisados.
- **Criterios de Éxito**: Funcionalidades opcionales funcionan, interfaz de Facade intacta.

## Consideraciones Técnicas
- **Lenguaje**: Java 17+.
- **Dependencias**: Solo bibliotecas estándar (java.time, java.util).
- **Validaciones**: Fechas (ingreso < egreso), tipos ("single", "double", "suite"), DNI no vacío.
- **Impresiones**: Cada método público imprime un mensaje simple por System.out.println.

Esta arquitectura asegura encapsulamiento, simplicidad y facilidad de mantenimiento, aplicando efectivamente el patrón Facade.