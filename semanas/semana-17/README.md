# Semana 17: Semana de exámenes finales

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Examen final integrador del curso.

**Examen final**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-17

## Objetivos

- Demostrar el dominio de los paradigmas vistos, en especial la POO en Java.
- Revisar tu desempeño y planear los siguientes cursos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Indicaciones del examen |
| 100 min | Examen final individual |
| 5 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 40 min | Revisión del examen y notas definitivas |
| 40 min | Ruta: Estructuras de Datos, Bases de Datos, Ingeniería de Software |
| 40 min | Evaluación del curso por parte de los estudiantes |

## Material de clase

- [Proyecto Fénix: integración de paradigmas](../../material/semana-17/proyecto-fenix.pdf) (PDF, 2.2 MB)

## Explicación

### Qué entra

Clases y objetos, encapsulamiento, static, herencia, clases abstractas, polimorfismo, interfaces, excepciones, JavaFX y programación funcional. Incluye diagrama de clases, seguimiento de código y un programa corto.

### Cómo prepararte

Repite los quices de las 16 semanas, rehaz el diagrama de clases de tu proyecto y practica escribir una jerarquía completa en papel.

## Diagrama: Mapa del curso

```mermaid
mindmap
  root((Paradigmas de Programación))
    Paradigmas
      Imperativo
      Orientado a objetos
      Funcional
    POO
      Clases y objetos
      Encapsulamiento
      Herencia
      Polimorfismo
      Interfaces
    Robustez
      Excepciones
    Interfaces gráficas
      JavaFX
      Binding
      Paneles y figuras
      Eventos
```

## Ejercicios de práctica (6)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué paradigma usa la palabra class? ¿Y las lambdas?

<details><summary>Ver solución</summary>

Orientado a objetos; funcional.

</details>

2. ¿Qué excepción lanza un casting inválido entre clases?

<details><summary>Ver solución</summary>

ClassCastException.

</details>

### Intermedio

3. Diagrama de clases de una tienda en línea con Producto (abstracta), Fisico y Digital, Carrito y la interfaz Descontable.

<details><summary>Ver solución</summary>

Fisico calcula envío; Digital no; ambas implementan Descontable.

</details>

4. Implementa el Carrito con streams para el total y una excepción CarritoVacioException al pagar.

<details><summary>Ver solución</summary>

total = items.stream().mapToDouble(Producto::precio).sum().

</details>

### Avanzado

5. Lleva la tienda a JavaFX: lista de productos, botón Agregar y total enlazado.

<details><summary>Ver solución</summary>

ListView para el catálogo, ObservableList para el carrito y un Label enlazado al total.

</details>

6. Explica en una página qué paradigma usaste en cada parte de tu proyecto final y por qué.

<details><summary>Ver solución</summary>

Modelo: OO; cálculos y filtros: funcional; interfaz: eventos.

</details>

## Taller en clase

1. Diseña y programa sin ayuda una jerarquía de tres clases con una clase abstracta y una interfaz.
2. Escribe un programa que lea datos con manejo de excepciones y los procese con streams.

## Evidencia de aprendizaje

Examen final (15 %). Límite de calificaciones del tercer corte y definitivas según el calendario académico.

## Videos y recursos

- [Buscar en YouTube: ejercicios programacion orientada a objetos java repaso](https://www.youtube.com/results?search_query=ejercicios+programacion+orientada+a+objetos+java+repaso)
- [Buscar en YouTube: ejercicios poo java examen](https://www.youtube.com/results?search_query=ejercicios+poo+java+examen)
