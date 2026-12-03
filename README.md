# U3-ejercicio39
# Jerarquía de Cursos y Capacitaciones Educativas

## Objetivo principal del ejercicio

Desarrollar un sistema en Java que represente distintas modalidades de cursos educativos mediante herencia, reutilizando atributos y métodos comunes y especializando los procesos de inscripción y cálculo de precios.

## Descripción

Se creó una clase base llamada `Curso`, que contiene los atributos nombre del curso, horas totales y precio base.

A partir de esta clase se desarrollaron tres clases hijas:

- `CursoGrabado`: incorpora plataforma de alojamiento y fecha límite de acceso.
- `MentoriaEnVivo`: incorpora enlace de videollamada y cupo máximo de asistentes.
- `TallerPresencial`: incorpora número de aula, dirección física y cupo máximo.

Cada clase hija sobrescribe los métodos `inscribirAlumno()` y `calcularPrecioFinal()` para aplicar reglas particulares según su modalidad.

También se implementó una lista `ArrayList<Curso>` para administrar los distintos cursos mediante polimorfismo.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.
- Colecciones con `ArrayList`.

## Resultado

El programa permite crear cursos de distintas modalidades, simular inscripciones, controlar los cupos disponibles, verificar restricciones de acceso y mostrar la oferta académica con sus precios finales.

Los descuentos y recargos utilizados son valores ficticios con fines educativos.
![U3 ejercicio39](U3%20ejercicio39.png)
