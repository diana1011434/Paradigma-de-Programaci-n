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

## ¿Dónde se usa esto?

- **Contratos entre equipos:** Un equipo define la interfaz `PasarelaPago` y otro la implementa con Wompi o PayU. Mientras se cumpla el contrato, todo encaja.
- **Ordenar cualquier cosa:** `Comparable` y `Comparator` son interfaces: implementándolas, Java sabe ordenar tus objetos.
- **Capacidades:** Un dron puede Volar y Grabar; un pato puede Volar y Nadar. Las interfaces modelan capacidades que cruzan jerarquías.

## Material de clase

- [Arquitectura y resiliencia: interfaces y excepciones](../../material/semana-08/interfaces-y-excepciones.pdf) (PDF, 2.9 MB)
- [Interfaces en Java: teoría y 10 ejercicios explicados](../../material/semana-08/interfaces-en-java.pdf) (PDF, 0.4 MB)
- [Taller de interfaces](../../material/semana-08/taller-interfaces.pdf) (PDF, 1.0 MB)

## Programa completo en Java: Casa inteligente con interfaces

Un panel que controla los dispositivos de una casa. Encendible, Regulable, Programable y ConsumeEnergia son interfaces: cada dispositivo implementa las que necesita y el panel arma sus botones preguntando con instanceof qué contratos cumple. ConsumeEnergia incluye un método default.

![Casa inteligente con interfaces](../../java/semana-08/CasaInteligente.png)

Código: [CasaInteligente.java](../../java/semana-08/CasaInteligente.java)

Para ejecutarlo: `java CasaInteligente.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el dispositivo Televisor que implemente Encendible, Regulable (volumen) y ConsumeEnergia.
2. Crea la interfaz Conectable con conectarWifi() y haz que la implementen dos dispositivos.
3. Agrega un modo "Salir de casa" que apague todo lo Encendible y cierre todas las Persianas.
4. Explica la diferencia entre una interfaz y una clase abstracta usando este ejemplo.

## Explicación

### Interfaz

Define **qué** debe saber hacer una clase, no **cómo**. Sus métodos son públicos y abstractos por defecto. Una clase puede implementar **varias** interfaces.

### Interfaz vs. clase abstracta

La clase abstracta comparte estado y código entre clases relacionadas (“es un”). La interfaz expresa una capacidad que pueden tener clases no relacionadas (“puede”): un pato y un avión pueden volar.

### Métodos default

Desde Java 8 una interfaz puede traer métodos con implementación (`default`), útiles para evolucionar la interfaz sin romper las clases existentes.

### Comparable

Implementar `Comparable<T>` y su método `compareTo` permite ordenar con `Collections.sort`. Retorna negativo, cero o positivo.

## Diagrama: Interfaces como capacidades

La flecha punteada significa “implementa”. Una clase puede implementar varias interfaces.

```mermaid
classDiagram
  class Volador {
    <<interface>>
    +volar() void
  }
  class Nadador {
    <<interface>>
    +nadar() void
  }
  class Pato
  class Dron
  class Pez
  Volador <|.. Pato
  Nadador <|.. Pato
  Volador <|.. Dron
  Nadador <|.. Pez
```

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

## Ejemplos resueltos

### Ejemplo 1: Interfaz y varias implementaciones

Una interfaz de notificaciones con tres implementaciones intercambiables.

```java
public interface Notificador {
    void enviar(String destino, String mensaje);
    default String firma() { return "— Poli"; }      // método por defecto
}
public class Correo implements Notificador {
    public void enviar(String d, String m) { System.out.println("Correo a " + d + ": " + m + " " + firma()); }
}
public class Sms implements Notificador {
    public void enviar(String d, String m) { System.out.println("SMS a " + d + ": " + m); }
}
// Notificador n = usarSms ? new Sms() : new Correo();
// n.enviar("3001234567", "Tu clase empieza a las 6 p. m.");
```

Salida / resultado:

```text
SMS a 3001234567: Tu clase empieza a las 6 p. m.
```

**Por qué funciona:** el código que usa Notificador no cambia aunque cambie la implementación.

### Ejemplo 2: Comparable para ordenar

Ordena estudiantes por promedio de mayor a menor.

```java
public class Estudiante implements Comparable<Estudiante> {
    String nombre; double promedio;
    Estudiante(String n, double p) { nombre = n; promedio = p; }
    @Override public int compareTo(Estudiante o) { return Double.compare(o.promedio, promedio); }
    @Override public String toString() { return nombre + " " + promedio; }
}
// List<Estudiante> l = new ArrayList<>(List.of(new Estudiante("Ana", 4.1), new Estudiante("Luis", 4.6)));
// Collections.sort(l);  -> [Luis 4.6, Ana 4.1]
```

Salida / resultado:

```text
[Luis 4.6, Ana 4.1]
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Diferencias entre clase abstracta e interfaz.

<details><summary>Ver solución</summary>

La abstracta puede tener atributos y constructores y se hereda solo una; la interfaz define un contrato (métodos abstractos, default y static) y se pueden implementar varias.

</details>

2. ¿Qué palabra se usa para implementar una interfaz?

<details><summary>Ver solución</summary>

implements.

</details>

3. ¿Puede una interfaz tener atributos?

<details><summary>Ver solución</summary>

Solo constantes (public static final).

</details>

### Intermedio

4. Interfaz Calculable con area(); haz que Terreno y Habitacion la implementen y suma las áreas de un arreglo de Calculable.

<details><summary>Ver solución</summary>

El arreglo es de tipo Calculable; cada objeto calcula su área.

</details>

5. Ordena productos por precio con un Comparator en lambda.

<details><summary>Ver solución</summary>

`lista.sort(Comparator.comparingDouble(Producto::getPrecio));`

</details>

6. Crea las interfaces Volador y Nadador y la clase Pato que implemente ambas.

<details><summary>Ver solución</summary>

`class Pato implements Volador, Nadador { … }`

</details>

### Avanzado

7. Diseña un sistema de reportes con la interfaz Exportable (exportar(): String) implementada por ExportarCSV, ExportarJSON y ExportarPDF (simulado).

<details><summary>Ver solución</summary>

El reporte recibe un Exportable por constructor (inyección de dependencias).

</details>

8. Explica el principio “programa contra interfaces, no contra implementaciones” con un ejemplo de List y ArrayList.

<details><summary>Ver solución</summary>

Declara `List<String> l = new ArrayList<>();`: si mañana necesitas LinkedList, solo cambias una línea.

</details>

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
- [Buscar en YouTube: interfaces en java explicacion](https://www.youtube.com/results?search_query=interfaces+en+java+explicacion)
- [Buscar en YouTube: comparable comparator java](https://www.youtube.com/results?search_query=comparable+comparator+java)
