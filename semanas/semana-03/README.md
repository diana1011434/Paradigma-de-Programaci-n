# Semana 3: Constructores, modificadores de acceso y encapsulamiento

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Crear objetos válidos desde el inicio y proteger su estado con private, getters y setters.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-3

## Objetivos

- Escribir constructores, incluido el uso de `this` y la sobrecarga.
- Aplicar los modificadores `public`, `private` y `protected`.
- Encapsular atributos con métodos de acceso que validan.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Caso: la cuenta bancaria con saldo negativo |
| 40 min | Constructores, this, sobrecarga |
| 50 min | Laboratorio: objetos en memoria |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Encapsulamiento: private + getters/setters con validación |
| 60 min | Taller: encapsular las clases de la semana 2 |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Proteger los datos:** Si el saldo de una cuenta fuera público, cualquier parte del programa podría ponerlo en un millón. El encapsulamiento obliga a pasar por métodos que validan.
- **APIs y librerías:** Las clases de Java exponen métodos públicos y esconden su implementación; así pueden mejorarla sin romper tu código.
- **Datos personales:** La Ley 1581 exige proteger los datos personales; en el código eso empieza con atributos privados y acceso controlado.

## Material de clase

- [Fundamentos de programación orientada a objetos](../../material/semana-03/fundamentos-poo.pdf) (PDF, 1.7 MB)
- [Diseño arquitectónico con diagramas de clases UML](../../material/semana-03/diagramas-de-clases-uml.pdf) (PDF, 1.9 MB)
- [Laboratorio: diagramas de clases UML e implementación en Java](../../material/semana-03/laboratorio-uml-y-java.pdf) (PDF, 0.6 MB)

## Programa completo en Java: Cajero con encapsulamiento

Opera cuentas bancarias: el saldo es private y solo cambia con depositar() y retirar(), que validan las reglas (montos positivos, saldo suficiente, tope máximo). La clase tiene tres constructores sobrecargados que se encadenan con this(...) y el historial se entrega como lista de solo lectura.

![Cajero con encapsulamiento](../../java/semana-03/CajeroEncapsulado.png)

Código: [CajeroEncapsulado.java](../../java/semana-03/CajeroEncapsulado.java)

Para ejecutarlo: `java CajeroEncapsulado.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el método transferir(destino, monto) que use retirar y depositar.
2. Agrega una clave de 4 dígitos que se valide antes de retirar, sin getter para la clave.
3. Cobra una comisión de $2.000 a partir del cuarto retiro del mes.
4. Explica por qué no existe setSaldo() y qué pasaría si fuera public.

## Explicación

### Constructor

Método especial con el **mismo nombre de la clase** y sin tipo de retorno. Se ejecuta con `new` y deja el objeto en un estado válido. Si no escribes ninguno, Java crea uno vacío por defecto.

### this y sobrecarga

`this.nombre = nombre` distingue el atributo del parámetro. Puedes tener varios constructores con distintos parámetros (sobrecarga) y uno puede llamar a otro con `this(...)`.

### Modificadores de acceso

`private`: solo dentro de la clase. Sin modificador: dentro del paquete. `protected`: paquete y subclases. `public`: desde cualquier lugar.

### Encapsulamiento

Los atributos son `private` y se accede a ellos mediante métodos `get` y `set`. Así la clase controla las reglas: un saldo no puede ser negativo, una nota debe estar entre 0 y 5.

## Diagrama: Encapsulamiento: atributos privados, métodos públicos

En UML: − privado, + público, # protegido. El saldo solo cambia a través de depositar y retirar.

```mermaid
classDiagram
  class Cuenta {
    -String numero
    -String titular
    -double saldo
    +Cuenta(String numero, String titular)
    +getSaldo() double
    +depositar(double valor) void
    +retirar(double valor) boolean
  }
```

## Código de ejemplo

```java
public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular) {
        this(titular, 0);                       // llama al otro constructor
    }
    public CuentaBancaria(String titular, double saldoInicial) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inválido");
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto debe ser positivo");
        saldo += monto;
    }
    public boolean retirar(double monto) {
        if (monto > saldo) return false;        // protege el estado
        saldo -= monto;
        return true;
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Clase encapsulada con constructor

El constructor obliga a crear la cuenta con datos válidos.

```java
public class Cuenta {
    private final String numero;
    private String titular;
    private double saldo;

    public Cuenta(String numero, String titular) {
        if (numero == null || numero.isBlank())
            throw new IllegalArgumentException("Número obligatorio");
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }
    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
    public void setTitular(String t) { if (t != null && !t.isBlank()) titular = t; }

    public void depositar(double v) {
        if (v <= 0) throw new IllegalArgumentException("El depósito debe ser positivo");
        saldo += v;
    }
    public boolean retirar(double v) {
        if (v <= 0 || v > saldo) return false;
        saldo -= v;
        return true;
    }
}
```

Salida / resultado:

```text
Cuenta c = new Cuenta("001", "Ana");
c.depositar(50000); c.retirar(80000) -> false
c.getSaldo() -> 50000.0
```

**Por qué funciona:** no hay setSaldo: el saldo solo cambia por operaciones válidas. this distingue el atributo del parámetro.

### Ejemplo 2: Sobrecarga de constructores

Varios constructores con distintos parámetros.

```java
public class Producto {
    private String nombre;
    private double precio;
    private int stock;
    public Producto(String nombre, double precio) { this(nombre, precio, 0); }
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre; this.precio = precio; this.stock = stock;
    }
}
```

**Por qué funciona:** this(...) llama a otro constructor de la misma clase y evita repetir código.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué diferencia hay entre private, public y protected?

<details><summary>Ver solución</summary>

private: solo la clase; public: todos; protected: la clase, sus subclases y el paquete.

</details>

2. Escribe el getter y el setter de un atributo private int edad que no acepte valores negativos.

<details><summary>Ver solución</summary>

`public void setEdad(int e) { if (e >= 0) edad = e; }`

</details>

3. ¿Qué es un constructor y en qué se diferencia de un método?

<details><summary>Ver solución</summary>

Tiene el mismo nombre de la clase, no tiene tipo de retorno y se ejecuta al hacer new.

</details>

### Intermedio

4. Encapsula la clase Estudiante: código obligatorio (final), nombre y promedio entre 0 y 5.

<details><summary>Ver solución</summary>

Constructor que valide, getters, setter de promedio con validación y sin setter de código.

</details>

5. Clase Termometro que guarde la temperatura en Celsius y tenga getFahrenheit() y setFahrenheit().

<details><summary>Ver solución</summary>

El atributo es uno solo; los métodos convierten: F = C × 9/5 + 32.

</details>

6. ¿Qué imprime? `Cuenta c = new Cuenta("1","Ana"); System.out.println(c.saldo);` desde otra clase.

<details><summary>Ver solución</summary>

No compila: saldo es private.

</details>

### Avanzado

7. Clase Fecha inmutable (atributos final, sin setters) con un método siguiente() que devuelva una NUEVA fecha.

<details><summary>Ver solución</summary>

Igual que String: en vez de modificar, devuelve un objeto nuevo.

</details>

8. Clase Carrito con una lista privada de productos: agregar, quitar, total y un método que devuelva una copia de la lista (no la original).

<details><summary>Ver solución</summary>

`public List<Producto> getItems() { return List.copyOf(items); }` evita que modifiquen la lista desde afuera.

</details>

## Taller en clase

1. Encapsula la clase `Libro`: atributos privados, constructor completo y getters/setters. El año no puede ser futuro.
2. Crea la clase `Estudiante` con dos constructores (solo nombre y código; todos los datos) y valida que el promedio esté entre 0 y 5.
3. Intenta acceder a un atributo `private` desde `main` y copia el mensaje de error del compilador.
4. Usa el laboratorio “Diseña tu clase” de la semana 2 para generar el código y compáralo con el tuyo.

## Reto de la semana

Diseña la clase `Fraccion` (numerador, denominador ≠ 0) con un constructor que simplifique automáticamente la fracción.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 9.4, 9.8, 9.9 y 10.2.

## Videos y recursos

- [Buscar en YouTube: constructores java this sobrecarga](https://www.youtube.com/results?search_query=constructores+java+this+sobrecarga)
- [Buscar en YouTube: encapsulamiento java getters setters](https://www.youtube.com/results?search_query=encapsulamiento+java+getters+setters)
- [Buscar en YouTube: encapsulamiento java getters setters](https://www.youtube.com/results?search_query=encapsulamiento+java+getters+setters)
- [Buscar en YouTube: constructores en java this](https://www.youtube.com/results?search_query=constructores+en+java+this)
