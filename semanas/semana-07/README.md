# Semana 7: Polimorfismo

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Una misma llamada, muchos comportamientos: enlace dinámico, upcasting y downcasting.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-7

## Objetivos

- Explicar el polimorfismo de subtipos y el enlace dinámico.
- Usar referencias del tipo padre para manejar objetos de distintas subclases.
- Usar `instanceof` y casting de forma segura.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Demostración: un solo for que calcula el área de muchas figuras |
| 40 min | Polimorfismo, enlace dinámico, upcasting |
| 50 min | Laboratorio de polimorfismo |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | instanceof, downcasting y pattern matching |
| 60 min | Taller: nómina polimórfica |
| 15 min | Quiz |

## Explicación

### Polimorfismo

Una variable de tipo `Figura` puede referenciar un `Circulo` o un `Rectangulo`. Al llamar `f.area()`, se ejecuta la versión del objeto real.

### Enlace dinámico

El método a ejecutar se decide **en tiempo de ejecución** según el tipo real del objeto, no el tipo de la variable. Esto permite agregar nuevas subclases sin cambiar el código que las usa.

### Upcasting y downcasting

Upcasting (hijo → padre) es automático y seguro. Downcasting (padre → hijo) requiere cast explícito y puede fallar con `ClassCastException`.

### instanceof

`if (f instanceof Circulo c) { c.getRadio(); }` verifica el tipo y, desde Java 16, declara la variable ya convertida.

## Código de ejemplo

```java
import java.util.List;

public class Nomina {
    public static void main(String[] args) {
        List<Empleado> empleados = List.of(
            new EmpleadoPlanta("Ana", 4_500_000),
            new Contratista("Luis", 120, 35_000),   // horas, valor hora
            new Practicante("Sofía")
        );
        double total = 0;
        for (Empleado e : empleados) {
            double s = e.calcularSalario();          // enlace dinámico
            System.out.printf("%-10s %,12.0f%n", e.getNombre(), s);
            total += s;
            if (e instanceof Contratista c) {        // pattern matching
                System.out.println("   horas trabajadas: " + c.getHoras());
            }
        }
        System.out.printf("Total nómina: %,.0f%n", total);
    }
}
```

## Taller en clase

1. Completa la nómina polimórfica con las tres subclases de `Empleado`.
2. Agrega una nueva subclase `Temporal` y verifica que la clase `Nomina` funciona sin modificarla.
3. Provoca a propósito una `ClassCastException` y luego corrígela con `instanceof`.
4. Explica con tus palabras la diferencia entre el tipo de la variable y el tipo del objeto.

## Reto de la semana

Crea un arreglo de `Animal` con perros, gatos y vacas; cada uno sobrescribe `hacerSonido()`. Cuenta cuántos de cada tipo hay usando `instanceof`.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 11.7 y 11.8.

## Videos y recursos

- [Buscar en YouTube: polimorfismo java explicacion ejemplos](https://www.youtube.com/results?search_query=polimorfismo+java+explicacion+ejemplos)
