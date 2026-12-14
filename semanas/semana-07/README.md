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

## ¿Dónde se usa esto?

- **Pagos en línea:** Una tienda recibe un Pago que puede ser tarjeta, PSE o Nequi; el código llama a pago.procesar() sin preguntar cuál es.
- **Videojuegos:** Un arreglo de Enemigo con zombis, robots y dragones: el ciclo llama a atacar() y cada uno ataca a su manera.

## Material de clase

- [Guía de estudio: 5 casos de uso de POO](../../material/semana-07/guia-5-casos-poo.pdf) (PDF, 0.9 MB)
- [Actividad: 5 casos de uso con los 4 pilares](../../material/semana-07/actividad-pilares-poo.pdf) (PDF, 0.1 MB)

## Programa completo en Java: Arena de combate polimórfica

Dos equipos se enfrentan por turnos. El juego solo conoce List y llama a atacar(objetivo): el Guerrero golpea y resiste más, el Mago puede hacer un crítico, el Arquero dispara dos flechas y el Sanador cura a su aliado más herido. Una misma llamada, comportamientos distintos.

![Arena de combate polimórfica](../../java/semana-07/ArenaPolimorfica.png)

Código: [ArenaPolimorfica.java](../../java/semana-07/ArenaPolimorfica.java)

Para ejecutarlo: `java ArenaPolimorfica.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la clase Ninja que esquiva la mitad de los ataques sobrescribiendo recibirDanio().
2. Agrega una interfaz Habilidad con un ataque especial que se use cada tres turnos.
3. Permite que el usuario elija los personajes de cada equipo antes de la batalla.
4. Cuenta el daño total causado por cada clase y muestra cuál es la más fuerte.

## Explicación

### Polimorfismo

Una variable de tipo `Figura` puede referenciar un `Circulo` o un `Rectangulo`. Al llamar `f.area()`, se ejecuta la versión del objeto real.

### Enlace dinámico

El método a ejecutar se decide **en tiempo de ejecución** según el tipo real del objeto, no el tipo de la variable. Esto permite agregar nuevas subclases sin cambiar el código que las usa.

### Upcasting y downcasting

Upcasting (hijo → padre) es automático y seguro. Downcasting (padre → hijo) requiere cast explícito y puede fallar con `ClassCastException`.

### instanceof

`if (f instanceof Circulo c) { c.getRadio(); }` verifica el tipo y, desde Java 16, declara la variable ya convertida.

## Diagrama: Una llamada, muchas formas

La variable es de tipo Pago; el objeto real decide qué versión de procesar se ejecuta (enlace dinámico).

```mermaid
sequenceDiagram
  participant T as Tienda
  participant P as Pago
  T->>P: procesar(80000)
  alt es PagoTarjeta
    P-->>T: cobra a la tarjeta con 2 % de comisión
  else es PagoPSE
    P-->>T: redirige al banco
  else es PagoNequi
    P-->>T: envía notificación al celular
  end
```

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

## Ejemplos resueltos

### Ejemplo 1: Polimorfismo con un arreglo de la superclase

Una nómina con distintos tipos de empleado.

```java
Empleado[] nomina = {
    new Empleado("Ana", 2_500_000),
    new Vendedor("Camilo", 2_000_000, 10_000_000),
    new Gerente("Sofía", 6_000_000, 1_500_000)
};
double total = 0;
for (Empleado e : nomina) {
    System.out.printf("%-8s %,12.0f%n", e.nombre, e.calcularSalario());
    total += e.calcularSalario();
}
System.out.printf("Total    %,12.0f%n", total);
```

Salida / resultado:

```text
Ana         2.500.000
Camilo      2.500.000
Sofía       7.500.000
Total      12.500.000
```

**Por qué funciona:** el mismo e.calcularSalario() ejecuta un código distinto según el objeto real.

### Ejemplo 2: instanceof y casting

A veces hay que saber el tipo real.

```java
for (Empleado e : nomina)
    if (e instanceof Vendedor v)       // pattern matching (Java 16+)
        System.out.println(v.nombre + " vendió " + v.getVentas());
```

**Por qué funciona:** si se abusa de instanceof, probablemente falta un método polimórfico.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Define polimorfismo con tus palabras.

<details><summary>Ver solución</summary>

Que una misma llamada a método se comporte distinto según el objeto que la recibe.

</details>

2. ¿Es válido `Figura f = new Circulo("azul", 3);`? ¿Y `Circulo c = new Figura(…);`?

<details><summary>Ver solución</summary>

Lo primero sí (un círculo es una figura). Lo segundo no (Figura es abstracta y no toda figura es círculo).

</details>

3. ¿Qué método se ejecuta en `Figura f = new Circulo(…); f.area();`?

<details><summary>Ver solución</summary>

El de Circulo.

</details>

### Intermedio

4. Arreglo de Figura con círculos, rectángulos y triángulos: muestra la de mayor área.

<details><summary>Ver solución</summary>

Recorre comparando area(); no necesitas saber el tipo de cada una.

</details>

5. Jerarquía Animal con hacerSonido(): Perro, Gato, Vaca. Recorre un arreglo y haz que todos suenen.

<details><summary>Ver solución</summary>

Cada subclase sobrescribe hacerSonido().

</details>

6. Explica la diferencia entre polimorfismo en tiempo de compilación y en tiempo de ejecución.

<details><summary>Ver solución</summary>

Compilación: sobrecarga (el compilador escoge por los parámetros). Ejecución: sobrescritura (la JVM escoge por el objeto real).

</details>

### Avanzado

7. Sistema de pagos: clase abstracta Pago con procesar(double) y hijas Tarjeta (2 % comisión), PSE (3.000 fijos) y Nequi (sin costo). Calcula el total cobrado de una lista de pagos.

<details><summary>Ver solución</summary>

Cada hija devuelve el valor con su costo; el total se suma polimórficamente.

</details>

8. Refactoriza este código eliminando el if por tipos: `if (f instanceof Circulo) … else if (f instanceof Rectangulo) …`

<details><summary>Ver solución</summary>

Mueve cada rama a un método sobrescrito en la subclase correspondiente.

</details>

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
- [Buscar en YouTube: polimorfismo java explicacion](https://www.youtube.com/results?search_query=polimorfismo+java+explicacion)
- [Buscar en YouTube: enlace dinamico java](https://www.youtube.com/results?search_query=enlace+dinamico+java)
