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

## ¿Dónde se usa esto?

- **Un mismo problema, varios estilos:** Calcular el total de un carrito de compras se puede escribir paso a paso (imperativo), con objetos Carrito y Producto (orientado a objetos) o con una cadena de funciones (funcional). Las empresas mezclan los tres.
- **SQL es declarativo:** Cuando escribes `SELECT` dices QUÉ quieres, no CÓMO buscarlo: eso es el paradigma declarativo.
- **Lenguajes multiparadigma:** Java, Python, JavaScript y Kotlin permiten programar con objetos y con funciones. Saber cuándo usar cada estilo es lo que hace a un buen programador.

## Material de clase

- [Paradigmas de programación](../../material/semana-01/paradigmas.pdf) (PDF, 2.1 MB)
- [Reglas del juego para las 16 semanas](../../material/semana-01/presentacion-del-curso.pdf) (PDF, 2.1 MB)
- [Video: paradigmas de programación](../../material/semana-01/paradigmas-de-programacion.mp4) (video, 20.4 MB)
- [Video: misión código, el recorrido del curso](../../material/semana-01/mision-codigo.mp4) (video, 35.6 MB)
- [Descargar Java (JDK 21 LTS, Eclipse Temurin)](https://adoptium.net/es/temurin/releases/?version=21) (enlace oficial)
- [Descargar Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/packages/) (enlace oficial)

## Programa completo en Java: Un problema, cuatro paradigmas

Escribe una lista de números y el programa suma los cuadrados de los pares de cuatro formas: imperativa (ciclos y variables que cambian), orientada a objetos (clases que colaboran), funcional (stream con filter y map) y recursiva/declarativa (definición por casos). Las cuatro dan el mismo resultado; compara el código.

![Un problema, cuatro paradigmas](../../java/semana-01/ComparadorParadigmas.png)

Código: [ComparadorParadigmas.java](../../java/semana-01/ComparadorParadigmas.java)

Para ejecutarlo: `java ComparadorParadigmas.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega un quinto enfoque con un ciclo while y un iterador.
2. Resuelve otro problema con los cuatro paradigmas: encontrar la palabra más larga de una frase.
3. Mide el tiempo de cada enfoque con una lista de un millón de números.
4. Escribe en un párrafo cuál te parece más claro y por qué.

## Explicación

### Paradigma

Un paradigma es un **modelo de pensamiento** para organizar un programa: qué es lo importante (instrucciones, objetos, funciones, reglas, eventos) y cómo se relaciona. Muchos lenguajes modernos, como Java, son multiparadigma.

### Imperativo y estructurado

Dice **cómo** hacer las cosas paso a paso, cambiando el estado de variables. C y el Java del primer semestre son ejemplos. La programación estructurada lo ordena con secuencia, decisión y repetición.

### Orientado a objetos

Organiza el programa en **objetos** que combinan datos (atributos) y comportamiento (métodos), y que colaboran enviándose mensajes. Java, C#, Python. Es el eje de este curso.

### Funcional, lógico y por eventos

Funcional: el programa es una composición de funciones sin efectos secundarios (Haskell, streams de Java). Lógico: se declaran hechos y reglas y el motor deduce (Prolog). Por eventos: el programa reacciona a clics, teclas o mensajes (interfaces gráficas).

## Diagrama: Familias de paradigmas

```mermaid
flowchart TD
  P["Paradigmas de programación"] --> I["Imperativo: CÓMO"]
  P --> D["Declarativo: QUÉ"]
  I --> E["Estructurado: C, Pascal"]
  I --> O["Orientado a objetos: Java, C#"]
  D --> F["Funcional: Haskell, streams de Java"]
  D --> L["Lógico: Prolog"]
  D --> Q["Consultas: SQL"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Sumar los pares: tres estilos

El mismo problema resuelto en estilo imperativo, orientado a objetos y funcional.

```java
int[] nums = {4, 7, 10, 3, 8};

// Imperativo: paso a paso, cambiando una variable
int suma = 0;
for (int n : nums) if (n % 2 == 0) suma += n;

// Orientado a objetos: el objeto sabe hacer el trabajo
class Lista {
    private final int[] datos;
    Lista(int[] d) { datos = d; }
    int sumaPares() { int s = 0; for (int n : datos) if (n % 2 == 0) s += n; return s; }
}
int suma2 = new Lista(nums).sumaPares();

// Funcional: se describe el resultado con funciones
int suma3 = java.util.Arrays.stream(nums).filter(n -> n % 2 == 0).sum();
```

Salida / resultado:

```text
Las tres dan 22
```

**Por qué funciona:** el resultado es el mismo; cambia la forma de pensar: instrucciones, objetos o funciones.

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. Clasifica como imperativo o declarativo: un ciclo for que suma; una consulta SQL; una receta de cocina; una fórmula de Excel.

<details><summary>Ver solución</summary>

Imperativo, declarativo, imperativo, declarativo.

</details>

2. Nombra un lenguaje de cada paradigma: estructurado, orientado a objetos, funcional, lógico.

<details><summary>Ver solución</summary>

C, Java, Haskell, Prolog.

</details>

3. ¿Qué significa que Java sea multiparadigma?

<details><summary>Ver solución</summary>

Que admite programación orientada a objetos (su base), imperativa y, desde Java 8, funcional con lambdas y streams.

</details>

### Intermedio

4. Escribe en estilo imperativo y en estilo funcional el conteo de palabras de más de 4 letras en un arreglo de String.

<details><summary>Ver solución</summary>

Imperativo: for + if + contador. Funcional: `Arrays.stream(p).filter(s -> s.length() > 4).count()`.

</details>

5. Investiga qué paradigma predomina en Python, JavaScript y Kotlin.

<details><summary>Ver solución</summary>

Los tres son multiparadigma: orientados a objetos con fuerte soporte funcional.

</details>

### Avanzado

6. Escribe el máximo de un arreglo en los tres estilos.

<details><summary>Ver solución</summary>

Imperativo con for; OO con un método de una clase; funcional con `Arrays.stream(a).max().getAsInt()`.

</details>

7. Escribe un ensayo corto (una página): ¿qué paradigma usarías para un videojuego, para un reporte de ventas y para un sistema bancario? Justifica.

<details><summary>Ver solución</summary>

Videojuego: OO (entidades con estado). Reporte: declarativo/funcional (transformar datos). Banco: OO para el modelo y funcional para cálculos.

</details>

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
- [Buscar en YouTube: paradigmas de programacion explicacion](https://www.youtube.com/results?search_query=paradigmas+de+programacion+explicacion)
- [Buscar en YouTube: programacion imperativa vs declarativa](https://www.youtube.com/results?search_query=programacion+imperativa+vs+declarativa)
