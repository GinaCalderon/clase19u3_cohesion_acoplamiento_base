# Taller Sesión 19 (Unidad 3) — Cohesión, Acoplamiento e Inyección por Constructor

**Institución:** ESPAM MFL • Carrera de Desarrollo de Software  
**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Lunes `14/12/2026` (`17:00 – 19:00` • 2 horas)

---

## 1. Contenido del Repositorio

- `guia_ta_resumen_sintesis_cohesion_acoplamiento_poo_clase19.md`: **Guía TA** de elaboración de resúmenes y síntesis sobre cohesión, acoplamiento y `ReservaAcoplada.java`.
- `src/ReservaAcoplada.java`: ejemplo de referencia con baja cohesión y alto acoplamiento para analizar en TA.
- `src/Reserva.java` y `src/ServicioNotificacion.java`: modelo de datos e interfaz base ya listos.
- `src/ValidadorReserva.java`: **`TODO 1`** (módulo cohesivo dedicado solo a validar reservas).
- `src/NotificacionConsola.java`: **`TODO 2`** (implementación para consola).
- `src/NotificacionCorreo.java`: **`TODO 3`** (implementación para correo).
- `src/GestorReservas.java`: **`TODO 4`** (desacoplamiento mediante inyección por constructor).
- `src/Main.java`: programa principal compilable desde el inicio.

---

## 2. Compilar y Ejecutar en Consola (JDK 17)

```bash
javac -d out src/*.java
java -cp out Main
```

---

## 3. Salida Esperada de Referencia al Completar Todos los `TODO`

```text
[Consola] RES-01 - Ana Ruiz ($135.00)
[Correo] RES-02 - Luis Vera ($120.00)
Reserva invalida: RES-03
```

---

## 4. Entrega en Moodle y Repositorio Público en GitHub

1. Clona o descarga este proyecto base, completa la guía `guia_ta_resumen_sintesis_cohesion_acoplamiento_poo_clase19.md` y resuelve los 4 `TODO`.
2. Sube tu proyecto completado a tu **repositorio público en GitHub**.
3. En Moodle entrega tu **informe PDF** (carátula ESPAM MFL, resumen y síntesis TA resuelta, captura limpia de consola y conclusiones) junto con el **enlace público a tu repositorio en GitHub**.
