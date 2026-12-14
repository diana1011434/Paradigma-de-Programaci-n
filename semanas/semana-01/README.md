# Semana 1: Introducción a los paradigmas de programación

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Presentación del curso. Formas distintas de pensar un programa: imperativo, orientado a objetos, funcional, lógico y por eventos.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-1

## Objetivos

- Conocer la metodología, la evaluación y el proyecto del curso.
- Definir paradigma de programación y reconocer los principales.
- Resolver un mismo problema con estilo imperativo, orientado a objetos y funcional.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Presentación del curso, aula virtual y proyecto |
| 35 min | ¿Qué es un paradigma? Historia breve de los lenguajes |
| 50 min | Actividad: el mismo problema en tres estilos |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso de Java: tipos, métodos, arreglos |
| 30 min | Diagnóstico práctico de programación |
| 60 min | Configurar el entorno: JDK 21, Eclipse/NetBeans y JavaFX |
| 15 min | Quiz |

## Explicación

### Paradigma

Un paradigma es un **modelo de pensamiento** para organizar un programa: qué es lo importante (instrucciones, objetos, funciones, reglas, eventos) y cómo se relaciona. Muchos lenguajes modernos, como Java, son multiparadigma.

### Imperativo y estructurado

Dice **cómo** hacer las cosas paso a paso, cambiando el estado de variables. C y el Java del primer semestre son ejemplos. La programación estructurada lo ordena con secuencia, decisión y repetición.

### Orientado a objetos

Organiza el programa en **objetos** que combinan datos (atributos) y comportamiento (métodos), y que colaboran enviándose mensajes. Java, C#, Python. Es el eje de este curso.

### Funcional, lógico y por eventos

Funcional: el programa es una composición de funciones sin efectos secundarios (Haskell, streams de Java). Lógico: se declaran hechos y reglas y el motor deduce (Prolog). Por eventos: el programa reacciona a clics, teclas o mensajes (interfaces gráficas).

## Un problema, tres estilos

Sumar los precios de los productos que cuestan más de 50.000.

```java
// 1. Imperativo
double total = 0;
for (int i = 0; i < precios.length; i++) {
    if (precios[i] > 50000) total += precios[i];
}

// 2. Orientado a objetos
Carrito carrito = new Carrito(productos);
double total2 = carrito.totalMayoresA(50000);

// 3. Funcional (streams)
double total3 = Arrays.stream(precios)
        .filter(p -> p > 50000)
        .sum();
```

## Taller en clase

1. Escribe en tus palabras qué es un paradigma y da un ejemplo de lenguaje para cada uno de los cinco vistos.
2. Resuelve de forma imperativa: dado un arreglo de notas, cuenta cuántas son mayores o iguales a 3.0.
3. Resuelve el mismo ejercicio con un stream (`filter` y `count`) usando el laboratorio como guía.
4. Investiga: ¿qué paradigma predomina en SQL, en Excel y en JavaScript del navegador?

## Reto de la semana

Escribe en pseudo-Prolog tres hechos y una regla sobre tu familia (padre, abuelo) y explica cómo el motor respondería “¿quién es abuelo de quién?”.

## Evidencia de aprendizaje

Taller de diagnóstico subido al aula virtual.

## Trabajo autónomo

Instala JDK 21, tu IDE y JavaFX (OpenJFX) siguiendo la guía del aula. Ejecuta un programa de prueba.

## Videos y recursos

- [Buscar en YouTube: paradigmas de programacion explicacion](https://www.youtube.com/results?search_query=paradigmas+de+programacion+explicacion)
- [OpenJFX: descargar e instalar JavaFX](https://openjfx.io/openjfx-docs/)
