# Semana 16: Programación funcional y por eventos

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Lambdas, interfaces funcionales, streams y manejo de eventos. Entrega final del proyecto.

**Entrega 3 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-16

## Objetivos

- Escribir expresiones lambda y usar interfaces funcionales.
- Procesar colecciones con streams: filter, map, reduce, collect.
- Integrar eventos, POO y excepciones en el proyecto final.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | De nuevo los paradigmas: del for al stream |
| 40 min | Lambdas, Function, Predicate, Consumer; streams |
| 50 min | Laboratorio de streams y eventos |
| 15 min | Indicaciones de la sustentación |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 100 min | Sustentación de la entrega 3 del proyecto por equipos |
| 20 min | Retroalimentación y supletorios |

## Explicación

### Lambdas

Una función anónima: `(a, b) -> a + b`. Se puede usar donde se espera una **interfaz funcional** (una interfaz con un solo método abstracto), como `Comparator` o `EventHandler`.

### Interfaces funcionales

`Predicate<T>` (T → boolean), `Function<T,R>` (T → R), `Consumer<T>` (T → nada), `Supplier<T>` (nada → T).

### Streams

Procesan colecciones de forma declarativa: `lista.stream().filter(...).map(...).collect(...)`. No modifican la colección original.

### Eventos

En una interfaz gráfica el flujo lo dirigen los eventos del usuario. Cada manejador es, muchas veces, una lambda: `boton.setOnAction(e -> guardar())`.

## Código de ejemplo

```java
record Estudiante(String nombre, String programa, double promedio) {}

List<Estudiante> lista = List.of(
    new Estudiante("Laura", "Sistemas", 4.6),
    new Estudiante("Andrés", "Industrial", 3.4),
    new Estudiante("Camila", "Sistemas", 4.1),
    new Estudiante("Mateo", "Sistemas", 2.8));

// Nombres de Sistemas con promedio >= 4, ordenados
List<String> destacados = lista.stream()
        .filter(e -> e.programa().equals("Sistemas"))
        .filter(e -> e.promedio() >= 4.0)
        .map(Estudiante::nombre)
        .sorted()
        .toList();                                   // [Camila, Laura]

double promedioGeneral = lista.stream()
        .mapToDouble(Estudiante::promedio)
        .average().orElse(0);

Map<String, Long> porPrograma = lista.stream()
        .collect(Collectors.groupingBy(Estudiante::programa, Collectors.counting()));
```

## Taller en clase

1. Reescribe con streams tres ciclos de tu proyecto.
2. Ordena la lista de estudiantes por promedio descendente con una lambda.
3. Cuenta cuántos estudiantes hay por programa con `groupingBy`.
4. Revisa tu proyecto con la rúbrica y corrige lo que falte.

## Reto de la semana

Con streams, encuentra el programa con el mayor promedio de sus estudiantes.

## Evidencia de aprendizaje

Tercera entrega del proyecto de auto-estudio con sustentación.

## Videos y recursos

- [Buscar en YouTube: lambdas y streams java explicacion](https://www.youtube.com/results?search_query=lambdas+y+streams+java+explicacion)
- [Buscar en YouTube: programacion funcional java](https://www.youtube.com/results?search_query=programacion+funcional+java)
