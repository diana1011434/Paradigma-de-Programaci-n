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

## ¿Dónde se usa esto?

- **Eventos en todas partes:** Cada clic, tecla o movimiento del mouse es un evento; la app reacciona con manejadores (lambdas).
- **Procesar datos:** Filtrar productos agotados, calcular el total de un carrito u ordenar por precio: los streams de Java lo hacen en una línea.

## Programa completo en Java: Gestor de tareas funcional y por eventos

Un gestor de tareas que combina los dos paradigmas: los eventos (clic, Enter, doble clic, Ctrl+N, Supr) se manejan con lambdas, y los filtros son Predicate combinados con and(). El orden usa Comparator y las estadísticas (porcentaje hecho, próxima a vencer, pendientes por materia) se calculan con streams.

![Gestor de tareas funcional y por eventos](../../java/semana-16/GestorTareasFX.png)

Código: [GestorTareasFX.java](../../java/semana-16/GestorTareasFX.java)

Necesita JavaFX: en Eclipse agrega la librería JavaFX y los argumentos de la máquina virtual `--module-path RUTA/javafx-sdk/lib --add-modules javafx.controls`.

### Retos para ampliar

1. Agrega un filtro de "vencen esta semana" como un nuevo Predicate.
2. Calcula con streams la materia con más tareas urgentes.
3. Permite editar una tarea con un diálogo al presionar Enter sobre ella.
4. Guarda y carga las tareas en un archivo CSV usando streams para leer las líneas.

## Explicación

### Lambdas

Una función anónima: `(a, b) -> a + b`. Se puede usar donde se espera una **interfaz funcional** (una interfaz con un solo método abstracto), como `Comparator` o `EventHandler`.

### Interfaces funcionales

`Predicate<T>` (T → boolean), `Function<T,R>` (T → R), `Consumer<T>` (T → nada), `Supplier<T>` (nada → T).

### Streams

Procesan colecciones de forma declarativa: `lista.stream().filter(...).map(...).collect(...)`. No modifican la colección original.

### Eventos

En una interfaz gráfica el flujo lo dirigen los eventos del usuario. Cada manejador es, muchas veces, una lambda: `boton.setOnAction(e -> guardar())`.

## Diagrama: Pipeline de un stream

Cada operación devuelve un nuevo stream; nada cambia la lista original.

```mermaid
flowchart LR
  L["lista de productos"] --> F["filter: stock > 0"]
  F --> M["map: precio × 1.19"]
  M --> S["sorted"]
  S --> R["collect: List"]
```

## Diagrama: Modelo de eventos

```mermaid
sequenceDiagram
  participant U as Usuario
  participant B as Button
  participant H as Manejador (lambda)
  U->>B: clic
  B->>H: ActionEvent
  H->>H: actualiza la interfaz
```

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

## Ejemplos resueltos

### Ejemplo 1: Streams sobre una lista de estudiantes

Promedio de los aprobados y nombres ordenados.

```java
record Est(String nombre, double nota) {}
List<Est> grupo = List.of(new Est("Ana", 4.1), new Est("Luis", 2.7),
                          new Est("Sofía", 4.8), new Est("Mateo", 3.2));

double promAprob = grupo.stream()
        .filter(e -> e.nota() >= 3)
        .mapToDouble(Est::nota)
        .average().orElse(0);

List<String> nombres = grupo.stream()
        .sorted(Comparator.comparingDouble(Est::nota).reversed())
        .map(Est::nombre)
        .toList();
```

Salida / resultado:

```text
promAprob = 4.03
nombres = [Sofía, Ana, Mateo, Luis]
```

**Por qué funciona:** se describe QUÉ se quiere (filtrar, transformar, ordenar) en lugar de escribir los ciclos: estilo declarativo.

### Ejemplo 2: Eventos de teclado y mouse

Mover un círculo con las flechas y cambiar su color al hacer clic.

```java
scene.setOnKeyPressed(e -> {
    switch (e.getCode()) {
        case LEFT -> c.setCenterX(c.getCenterX() - 10);
        case RIGHT -> c.setCenterX(c.getCenterX() + 10);
        case UP -> c.setCenterY(c.getCenterY() - 10);
        case DOWN -> c.setCenterY(c.getCenterY() + 10);
    }
});
c.setOnMouseClicked(e -> c.setFill(Color.color(Math.random(), Math.random(), Math.random())));
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Escribe una lambda que reciba un número y devuelva su cuadrado.

<details><summary>Ver solución</summary>

`Function<Integer,Integer> f = x -> x * x;`

</details>

2. ¿Qué hacen filter, map y reduce?

<details><summary>Ver solución</summary>

filter selecciona, map transforma cada elemento y reduce combina todos en un resultado.

</details>

3. Cuenta cuántas palabras de una lista empiezan por “a”.

<details><summary>Ver solución</summary>

`lista.stream().filter(p -> p.startsWith("a")).count()`

</details>

### Intermedio

4. Suma los precios con IVA de los productos con stock.

<details><summary>Ver solución</summary>

`productos.stream().filter(p -> p.stock() > 0).mapToDouble(p -> p.precio() * 1.19).sum()`

</details>

5. Agrupa estudiantes por estado (Aprobado/Reprobado).

<details><summary>Ver solución</summary>

`Collectors.groupingBy(e -> e.nota() >= 3 ? "Aprobado" : "Reprobado")`

</details>

6. En JavaFX, muestra las coordenadas del mouse en un Label mientras se mueve.

<details><summary>Ver solución</summary>

`pane.setOnMouseMoved(e -> label.setText(e.getX() + ", " + e.getY()));`

</details>

### Avanzado

7. Juego: un círculo que se mueve solo con un AnimationTimer y rebota en los bordes.

<details><summary>Ver solución</summary>

En handle(now) suma dx y dy; si el centro toca un borde, invierte el signo.

</details>

8. Reescribe con streams un método imperativo de tu proyecto que filtre y sume datos.

<details><summary>Ver solución</summary>

Compara la legibilidad de ambas versiones.

</details>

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
- [Buscar en YouTube: streams java filter map reduce](https://www.youtube.com/results?search_query=streams+java+filter+map+reduce)
- [Buscar en YouTube: lambdas java explicacion](https://www.youtube.com/results?search_query=lambdas+java+explicacion)
- [Buscar en YouTube: eventos javafx teclado mouse](https://www.youtube.com/results?search_query=eventos+javafx+teclado+mouse)
