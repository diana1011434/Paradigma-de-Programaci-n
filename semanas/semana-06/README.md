# Semana 6: Sobrescritura de métodos y clases abstractas

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Especializar el comportamiento heredado y definir moldes que no se pueden instanciar.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-6

## Objetivos

- Sobrescribir métodos con `@Override`.
- Diferenciar sobrecarga y sobrescritura.
- Declarar clases y métodos abstractos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización de resultados del parcial 1 |
| 35 min | @Override, toString, equals; sobrecarga vs. sobrescritura |
| 50 min | Taller: sobrescribir toString y equals |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | abstract: clases y métodos |
| 60 min | Laboratorio: la jerarquía Figura |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Plantillas de documentos:** Una clase abstracta es como una plantilla: define la estructura (todo informe tiene encabezado y cuerpo) y cada hija completa lo que falta.
- **Figuras geométricas:** No existe “una figura” en general: existen círculos y rectángulos. Figura es abstracta y area() se implementa en cada hija.

## Material de clase

- [Los 4 pilares de la POO](../../material/semana-06/cuatro-pilares-poo.pdf) (PDF, 2.0 MB)
- [Pilares de la POO: 20 casos explicados](../../material/semana-06/pilares-poo-20-casos.pdf) (PDF, 0.8 MB)

## Programa completo en Java: Editor de figuras con una clase abstracta

Figura es una clase abstracta: no se puede crear con new y obliga a sus hijas a implementar area(), perimetro() y forma(). Círculo, Rectángulo, Triángulo y Hexágono sobrescriben esos métodos con @Override. Haz clic en el lienzo para agregar figuras y mira cómo cada una calcula su área.

![Editor de figuras con una clase abstracta](../../java/semana-06/EditorFiguras.png)

Código: [EditorFiguras.java](../../java/semana-06/EditorFiguras.java)

Para ejecutarlo: `java EditorFiguras.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la figura Estrella con su área y perímetro.
2. Permite seleccionar una figura con clic y moverla arrastrando el mouse.
3. Ordena la lista de figuras por área implementando Comparable.
4. Sobrescribe equals() para que dos figuras sean iguales si son de la misma clase y tienen la misma área.

## Explicación

### Sobrescritura

La subclase redefine un método heredado con la **misma firma**. `@Override` pide al compilador verificar que realmente sobrescribes: si te equivocas en el nombre, avisa.

### Sobrecarga

Varios métodos con el **mismo nombre** pero **distintos parámetros** en la misma clase. Se decide en compilación. La sobrescritura, en cambio, se decide en ejecución.

### Clase abstracta

`abstract class Figura` no se puede instanciar: es un concepto general. Puede tener atributos, constructores y métodos con código, además de métodos abstractos.

### Método abstracto

`public abstract double area();` no tiene cuerpo. Toda subclase concreta está obligada a implementarlo.

## Diagrama: Clase abstracta y sus hijas

Los métodos con * son abstractos: no tienen cuerpo en Figura y las hijas están obligadas a implementarlos.

```mermaid
classDiagram
  class Figura {
    <<abstract>>
    #String color
    +area()* double
    +perimetro()* double
    +descripcion() String
  }
  class Circulo {
    -double radio
    +area() double
    +perimetro() double
  }
  class Rectangulo {
    -double base
    -double altura
    +area() double
    +perimetro() double
  }
  Figura <|-- Circulo
  Figura <|-- Rectangulo
```

## Código de ejemplo

```java
public abstract class Figura {
    private final String nombre;
    protected Figura(String nombre) { this.nombre = nombre; }
    public abstract double area();               // sin cuerpo
    @Override
    public String toString() {                   // sobrescribe Object.toString
        return String.format("%s de área %.2f", nombre, area());
    }
}

public class Rectangulo extends Figura {
    private final double base, altura;
    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base; this.altura = altura;
    }
    @Override
    public double area() { return base * altura; }
}

// Figura f = new Figura("x");     // ✘ no compila: es abstracta
// Figura f = new Rectangulo(3, 4); // ✔
```

## Ejemplos resueltos

### Ejemplo 1: Figura abstracta

Figura define el contrato; cada hija lo cumple a su manera.

```java
public abstract class Figura {
    protected String color;
    public Figura(String color) { this.color = color; }
    public abstract double area();
    public abstract double perimetro();
    public String descripcion() {
        return String.format("%s %s: área %.2f, perímetro %.2f",
                getClass().getSimpleName(), color, area(), perimetro());
    }
}
public class Circulo extends Figura {
    private final double r;
    public Circulo(String color, double r) { super(color); this.r = r; }
    @Override public double area() { return Math.PI * r * r; }
    @Override public double perimetro() { return 2 * Math.PI * r; }
}
```

Salida / resultado:

```text
new Circulo("rojo", 2).descripcion()
Circulo rojo: área 12,57, perímetro 12,57
```

**Por qué funciona:** descripcion() está en la clase padre y llama a area(), que se resuelve en la hija.

### Ejemplo 2: toString y equals sobrescritos

Todas las clases heredan de Object; sobrescribir toString y equals es la práctica profesional.

```java
@Override
public String toString() { return "Circulo[r=" + r + "]"; }

@Override
public boolean equals(Object o) {
    return o instanceof Circulo c && c.r == this.r;
}
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Se puede hacer new de una clase abstracta?

<details><summary>Ver solución</summary>

No. Solo de sus subclases concretas.

</details>

2. ¿Qué hace la anotación @Override?

<details><summary>Ver solución</summary>

Le pide al compilador verificar que el método realmente sobrescribe uno del padre; detecta errores de escritura.

</details>

3. Diferencia entre sobrecarga y sobrescritura.

<details><summary>Ver solución</summary>

Sobrecarga: mismo nombre, distintos parámetros, en la misma clase. Sobrescritura: mismo método redefinido en la subclase.

</details>

### Intermedio

4. Agrega Triangulo (tres lados) a la jerarquía de Figura. Usa la fórmula de Herón para el área.

<details><summary>Ver solución</summary>

s = (a + b + c) / 2; área = √(s(s−a)(s−b)(s−c)).

</details>

5. Crea la clase abstracta Notificacion con el método abstracto enviar(String msg) y las hijas Correo, SMS y WhatsApp.

<details><summary>Ver solución</summary>

Cada hija implementa enviar con su propio mensaje en consola.

</details>

6. Sobrescribe toString en Empleado y en Vendedor (que agregue las ventas usando super.toString()).

<details><summary>Ver solución</summary>

`return super.toString() + ", ventas=" + ventas;`

</details>

### Avanzado

7. Patrón plantilla: clase abstracta Informe con un método final generar() que llama a encabezado(), cuerpo() y pie(); las hijas implementan cuerpo().

<details><summary>Ver solución</summary>

generar() es final para que el orden no cambie; cuerpo() es abstracto.

</details>

8. Ordena un arreglo de Figura por área con `Arrays.sort` y un Comparator.

<details><summary>Ver solución</summary>

`Arrays.sort(figs, Comparator.comparingDouble(Figura::area));`

</details>

## Taller en clase

1. Sobrescribe `toString()` en `Estudiante` y `Docente`.
2. Sobrescribe `equals()` en `Estudiante` para que dos estudiantes sean iguales si tienen el mismo código.
3. Convierte `Empleado` en clase abstracta con el método abstracto `calcularSalario()` e impleméntalo en cada subclase.
4. Escribe dos métodos sobrecargados `area(double r)` y `area(double b, double h)` y explica la diferencia con sobrescribir.

## Reto de la semana

Agrega `Triangulo` y `Circulo` a la jerarquía de `Figura` y ordena un arreglo de figuras por área.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 1 para quienes tengan permiso.

## Lectura

Liang (2014), secciones 11.4, 11.5 y 13.2.

## Videos y recursos

- [Buscar en YouTube: override java sobrescritura de metodos](https://www.youtube.com/results?search_query=override+java+sobrescritura+de+metodos)
- [Buscar en YouTube: clases abstractas java](https://www.youtube.com/results?search_query=clases+abstractas+java)
- [Buscar en YouTube: clases abstractas java](https://www.youtube.com/results?search_query=clases+abstractas+java)
- [Buscar en YouTube: sobrescritura de metodos java override](https://www.youtube.com/results?search_query=sobrescritura+de+metodos+java+override)
