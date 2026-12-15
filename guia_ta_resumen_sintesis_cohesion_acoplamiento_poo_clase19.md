# Guía de Trabajo Autónomo (TA — 1.0h): Elaboración de Resúmenes y Síntesis — Sesión 19

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)
**Docente:** Ing. Luiggi Alexander Jalca Saltos
**Fecha de Sesión:** Lunes `14/12/2026`
**Actividad SGA:** Elaboración de resúmenes y síntesis sobre cohesión, acoplamiento e inyección por constructor

---

## Objetivo
Elaborar un resumen y síntesis estructurada diferenciando **alta cohesión** y **bajo acoplamiento**, analizando además cómo desacoplar `src/ReservaAcoplada.java` antes de codificar en Java.

---

## 1. Síntesis de Conceptos Clave (Completa con tus palabras)

### A) Alta Cohesión Funcional
1. **Definición corta (1–2 líneas):** Es cuando una clase o módulo tiene una única responsabilidad clara y bien definida, agrupando solo los datos y métodos que trabajan juntos para ese propósito.
2. **Ejemplo de la vida real:** Un cuchillo de chef usado exclusivamente para cortar alimentos, o una cafetera dedicada solo a preparar café.
3. **¿Qué ocurre cuando una clase tiene baja cohesión?** Se vuelve difícil de entender, mantener y probar, y cualquier cambio en una parte puede romper otras funciones mezcladas en la misma clase.

### B) Bajo Acoplamiento e Inyección por Constructor
1. **Definición corta (1–2 líneas):** El bajo acoplamiento significa que una clase depende lo mínimo indispensable de otras, y la inyección por constructor consiste en recibir esas dependencias desde afuera al crear el objeto.
2. **¿Por qué hacer `new ClaseConcreta()` dentro del gestor aumenta el acoplamiento?** Porque obliga al gestor a conocer y atarse a una implementación específica, haciendo que cambiar el comportamiento exija modificar el código del gestor.
3. **¿Cómo reduce el acoplamiento pasar una interfaz en el constructor?** Porque el gestor solo depende de un contrato abstracto y puede recibir distintas implementaciones (consola, correo, pruebas, etc.) sin cambiar su propio código.

---

## 2. Cuadro Síntesis: Cohesión × Acoplamiento

| Combinación | ¿Cómo luce en código? | ¿Es recomendable? |
| :--- | :--- | :---: |
| **Alta Cohesión + Bajo Acoplamiento** *(Meta)* | Clases enfocadas en una sola tarea (como `ValidadorReserva` o `GestorReservas`) que reciben abstracciones/dependencias por constructor en lugar de crear `new` fijos adentro. | **Sí** |
| **Baja Cohesión + Alto Acoplamiento** *(Riesgo)* | Una clase monolítica que valida, calcula y envía mensajes a la vez, instanciando directamente clases concretas o salidas fijas dentro de sus métodos. | **No** |

---

## 3. Síntesis sobre `ReservaAcoplada.java`

Revisa `src/ReservaAcoplada.java` en el proyecto base y redacta 2 mejoras concretas para transformarla en clases cohesivas y desacopladas (`ValidadorReserva`, `ServicioNotificacion` y `GestorReservas`):
1. **Mejora de cohesión:** Separar la validación de los datos de la reserva (`ValidadorReserva`) y el envío de notificaciones (`ServicioNotificacion` con `NotificacionConsola` y `NotificacionCorreo`) en clases independientes, dejando a `GestorReservas` orquestar el flujo.
2. **Mejora de acoplamiento:** Reemplazar la salida fija acoplada en el método `registrar` por la inyección de `ValidadorReserva` y `ServicioNotificacion` en el constructor de `GestorReservas` para poder cambiar el canal de notificación sin modificar la lógica de gestión.