# Semana 8: Interfaces

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Contratos de comportamiento: implements, múltiples interfaces y métodos default.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-8

## Objetivos

- Declarar e implementar interfaces.
- Diferenciar interfaz y clase abstracta.
- Usar interfaces del JDK como `Comparable`.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Analogía: el enchufe y los aparatos |
| 40 min | interface, implements, métodos default y static |
| 50 min | Laboratorio: ¿compila o no compila? |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Comparable y Comparator: ordenar objetos |
| 60 min | Taller |
| 15 min | Quiz |

## Explicación

### Interfaz

Define **qué** debe saber hacer una clase, no **cómo**. Sus métodos son públicos y abstractos por defecto. Una clase puede implementar **varias** interfaces.

### Interfaz vs. clase abstracta

La clase abstracta comparte estado y código entre clases relacionadas (“es un”). La interfaz expresa una capacidad que pueden tener clases no relacionadas (“puede”): un pato y un avión pueden volar.

### Métodos default

Desde Java 8 una interfaz puede traer métodos con implementación (`default`), útiles para evolucionar la interfaz sin romper las clases existentes.

### Comparable

Implementar `Comparable<T>` y su método `compareTo` permite ordenar con `Collections.sort`. Retorna negativo, cero o positivo.

## Código de ejemplo

```java
public interface Pagable {
    double valorAPagar();
    default String resumen() {
        return String.format("A pagar: $%,.0f", valorAPagar());
    }
}

public class Factura implements Pagable, Comparable<Factura> {
    private final String cliente;
    private final double total;
    public Factura(String cliente, double total) { this.cliente = cliente; this.total = total; }
    @Override public double valorAPagar() { return total; }
    @Override public int compareTo(Factura otra) {
        return Double.compare(this.total, otra.total);   // orden por total
    }
}

// Un Empleado también puede ser Pagable, aunque no tenga relación con Factura:
// List<Pagable> pagos = List.of(new Factura("Ana", 90000), new EmpleadoPlanta("Luis", 4e6));
```

## Taller en clase

1. Crea la interfaz `Pagable` e impleméntala en `Factura` y en `Empleado`. Suma todos los pagos en una sola lista.
2. Haz que `Estudiante` implemente `Comparable` para ordenar por promedio.
3. Ordena una lista de estudiantes por nombre usando un `Comparator`.
4. Tabla comparativa: clase abstracta vs. interfaz (instanciación, atributos, herencia múltiple, cuándo usar).

## Reto de la semana

Diseña las interfaces `Volador`, `Nadador` y `Corredor` y las clases `Pato`, `Pinguino` y `Avestruz`. ¿Cómo recorres solo a los que vuelan?

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), sección 13.5.

## Videos y recursos

- [Buscar en YouTube: interfaces java implements default](https://www.youtube.com/results?search_query=interfaces+java+implements+default)
- [Buscar en YouTube: comparable comparator java](https://www.youtube.com/results?search_query=comparable+comparator+java)
