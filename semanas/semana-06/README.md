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

## Explicación

### Sobrescritura

La subclase redefine un método heredado con la **misma firma**. `@Override` pide al compilador verificar que realmente sobrescribes: si te equivocas en el nombre, avisa.

### Sobrecarga

Varios métodos con el **mismo nombre** pero **distintos parámetros** en la misma clase. Se decide en compilación. La sobrescritura, en cambio, se decide en ejecución.

### Clase abstracta

`abstract class Figura` no se puede instanciar: es un concepto general. Puede tener atributos, constructores y métodos con código, además de métodos abstractos.

### Método abstracto

`public abstract double area();` no tiene cuerpo. Toda subclase concreta está obligada a implementarlo.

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
