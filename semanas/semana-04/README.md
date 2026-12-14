# Semana 4: Constantes y miembros estáticos

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Lo que pertenece a la clase y no a cada objeto: static, final y clases utilitarias.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-4

## Objetivos

- Diferenciar miembros de instancia y miembros de clase (`static`).
- Declarar constantes con `static final`.
- Diseñar métodos utilitarios estáticos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Pregunta: ¿cuántas cuentas se han creado en el banco? |
| 40 min | static: atributos y métodos de clase; final |
| 50 min | Laboratorio: contador de objetos |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 30 min | Clases utilitarias: Math, Arrays; el método main |
| 65 min | Taller |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Constantes del negocio:** El IVA (19 %), el salario mínimo o el número máximo de créditos se definen una sola vez como constantes.
- **Contadores globales:** Un sistema cuenta cuántos pedidos se han creado con un atributo static compartido por todos los objetos.
- **Clases de utilidades:** `Math.sqrt` o `Integer.parseInt` son métodos static: no necesitas crear un objeto para usarlos.

## Material de clase

- [Diseño arquitectónico moderno: taller práctico de POO](../../material/semana-04/taller-practico-poo.pdf) (PDF, 2.8 MB)
- [Taller integral de POO](../../material/semana-04/taller-integral-poo.pdf) (PDF, 0.2 MB)

## Programa completo en Java: Parqueadero con miembros estáticos

Un parqueadero de 10 puestos. CAPACIDAD y TARIFA_MINUTO son constantes (static final); el total de vehículos y el dinero recaudado son atributos static compartidos por todos; cada vehículo guarda su placa y su hora de entrada. calcularTarifa es un método estático que se usa sin crear objetos.

![Parqueadero con miembros estáticos](../../java/semana-04/Parqueadero.png)

Código: [Parqueadero.java](../../java/semana-04/Parqueadero.java)

Para ejecutarlo: `java Parqueadero.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega una tarifa nocturna como constante y úsala después de las 8 p. m.
2. Lleva en un atributo static la placa del vehículo que más tiempo ha estado.
3. Crea una clase de utilidades con métodos estáticos para validar placas de carro y de moto.
4. Explica por qué totalVehiculos no puede ser un atributo de instancia.

## Explicación

### static

Un atributo `static` existe **una sola vez** para toda la clase y lo comparten todos los objetos. Un método `static` se llama con el nombre de la clase: `Math.sqrt(9)`.

### Restricción

Un método estático no puede usar atributos de instancia ni `this`, porque no se ejecuta sobre un objeto concreto. Por eso `main` no puede llamar directamente métodos no estáticos.

### final

Una variable `final` no cambia después de asignarse. Las constantes de clase se escriben `public static final double IVA = 0.19;` en MAYÚSCULAS.

### Cuándo usar static

Contadores globales, constantes, métodos que no dependen del estado de un objeto (conversiones, validaciones, fábricas).

## Diagrama: Miembros de instancia y de clase

Lo subrayado (static, con $ en Mermaid) pertenece a la clase y lo comparten todos los objetos.

```mermaid
classDiagram
  class Pedido {
    +IVA$ double = 0.19
    -contador$ int
    -int numero
    -double subtotal
    +Pedido(double subtotal)
    +total() double
    +getContador()$ int
  }
```

## Código de ejemplo

```java
public class Producto {
    public static final double IVA = 0.19;   // constante de clase
    private static int creados = 0;          // compartido por todos

    private final String codigo;             // no cambia después de construir
    private double precio;

    public Producto(double precio) {
        creados++;
        this.codigo = "P-" + String.format("%03d", creados);
        this.precio = precio;
    }
    public double precioConIva() { return precio * (1 + IVA); }
    public String getCodigo() { return codigo; }
    public static int getCreados() { return creados; }

    public static void main(String[] args) {
        Producto a = new Producto(10000), b = new Producto(25000);
        System.out.println(b.getCodigo() + " " + b.precioConIva());
        System.out.println("Productos creados: " + Producto.getCreados());   // 2
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Contador de objetos y constante

Cada pedido recibe un número consecutivo.

```java
public class Pedido {
    public static final double IVA = 0.19;
    private static int contador = 0;
    private final int numero;
    private final double subtotal;

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
        this.numero = ++contador;
    }
    public double total() { return subtotal * (1 + IVA); }
    public static int getContador() { return contador; }
    public int getNumero() { return numero; }
}
// new Pedido(10000); new Pedido(25000);
// Pedido.getContador() -> 2
```

Salida / resultado:

```text
2
```

**Por qué funciona:** contador es uno solo para toda la clase; numero es distinto en cada objeto.

### Ejemplo 2: Clase de utilidades

Métodos static que no dependen de ningún objeto.

```java
public final class Conversor {
    private Conversor() {}                 // no se puede instanciar
    public static double cAf(double c) { return c * 9 / 5 + 32; }
    public static double kmAMillas(double km) { return km * 0.621371; }
}
// Conversor.cAf(30) -> 86.0
```

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué significa final en una variable, en un método y en una clase?

<details><summary>Ver solución</summary>

Variable: no cambia. Método: no se puede sobrescribir. Clase: no se puede heredar.

</details>

2. Declara la constante del salario mínimo de 2027 con la convención de nombres de Java.

<details><summary>Ver solución</summary>

`public static final double SALARIO_MINIMO = …;` (mayúsculas con guion bajo).

</details>

3. ¿Puede un método static usar un atributo de instancia directamente? ¿Por qué?

<details><summary>Ver solución</summary>

No: el método static no pertenece a ningún objeto, así que no sabe de cuál objeto leer el atributo.

</details>

### Intermedio

4. Clase Estudiante con un código autogenerado “EST-001”, “EST-002”… usando un contador static.

<details><summary>Ver solución</summary>

`codigo = String.format("EST-%03d", ++contador);`

</details>

5. Crea una clase de utilidades ValidarDatos con métodos static esCorreo(String) y esCelular(String) (10 dígitos que empiezan por 3).

<details><summary>Ver solución</summary>

`return s.matches("3\\d{9}");`

</details>

### Avanzado

6. Implementa el patrón Singleton: una clase Configuracion de la que solo pueda existir un objeto.

<details><summary>Ver solución</summary>

Constructor private, atributo `private static Configuracion instancia` y método `static getInstancia()` que la crea la primera vez.

</details>

7. Explica por qué el método main es static.

<details><summary>Ver solución</summary>

Porque la JVM lo llama sin haber creado ningún objeto de la clase.

</details>

## Taller en clase

1. Agrega a `Estudiante` un contador estático y un código automático “EST-001”, “EST-002”…
2. Crea la clase utilitaria `Validador` con métodos estáticos `esCorreo`, `esCelular` (10 dígitos que empiezan por 3) y `esNota`.
3. Explica por qué este código no compila: `static void f() { System.out.println(this.nombre); }`
4. Declara las constantes de un parqueadero (tarifa por minuto, tarifa plena) y úsalas en una clase `Tiquete`.

## Reto de la semana

Implementa el patrón Singleton para una clase `Configuracion` que solo puede tener una instancia.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 2.7 y 9.7.

## Videos y recursos

- [Buscar en YouTube: static en java explicacion atributos metodos](https://www.youtube.com/results?search_query=static+en+java+explicacion+atributos+metodos)
- [Buscar en YouTube: patron singleton java](https://www.youtube.com/results?search_query=patron+singleton+java)
- [Buscar en YouTube: static en java explicacion](https://www.youtube.com/results?search_query=static+en+java+explicacion)
- [Buscar en YouTube: final y constantes en java](https://www.youtube.com/results?search_query=final+y+constantes+en+java)
