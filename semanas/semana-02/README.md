# Semana 2: Conceptos básicos de POO: clases, objetos, atributos y métodos

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Modelar el mundo real con clases y crear objetos. Primer diagrama de clases UML.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-2

## Objetivos

- Diferenciar clase y objeto.
- Declarar una clase con atributos y métodos y crear objetos con `new`.
- Representar una clase en un diagrama UML.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Actividad: la clase “Celular” y los celulares del salón |
| 40 min | Clase, objeto, atributo, método, estado, identidad |
| 50 min | Laboratorio: diseña tu clase |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 30 min | Diagrama de clases UML: compartimentos y visibilidad |
| 65 min | Taller de modelado |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Plataformas de estudiantes:** En el sistema académico cada estudiante es un objeto de la clase Estudiante, con atributos (código, nombre, promedio) y métodos (matricular, calcularPromedio).
- **Apps de domicilios:** Pedido, Restaurante, Domiciliario y Cliente son clases; cada pedido que haces es un objeto nuevo.
- **Videojuegos:** Cada enemigo en pantalla es un objeto de la clase Enemigo, con su propia vida y posición.

## Material de clase

- [Arquitectura de objetos](../../material/semana-02/arquitectura-de-objetos.pdf) (PDF, 2.0 MB)
- [Del plano a la realidad: metodología de solución](../../material/semana-02/del-plano-a-la-realidad.pdf) (PDF, 2.1 MB)
- [Clase práctica de POO en Java](../../material/semana-02/clase-poo-java.pdf) (PDF, 4.0 MB)
- [Video: POO](../../material/semana-02/poo.mp4) (video, 2.6 MB)
- [Video: POO en Java y UML](../../material/semana-02/poo-java-y-uml.mp4) (video, 39.8 MB)

## Programa completo en Java: Mascotas virtuales

La clase Mascota es el molde: tiene atributos (nombre, energía, hambre, felicidad) y métodos (alimentar, jugar, dormir). Crea varios objetos con new y observa que cada uno guarda su propio estado, que cambia con el tiempo y con los métodos que le llames.

![Mascotas virtuales](../../java/semana-02/MascotaVirtual.png)

Código: [MascotaVirtual.java](../../java/semana-02/MascotaVirtual.java)

Para ejecutarlo: `java MascotaVirtual.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el atributo edad en días y el método cumplirAnios().
2. Agrega el método bañar() y el atributo limpieza.
3. Haz que la mascota se enferme si el hambre llega a 100 y agrega el método curar().
4. Dibuja la clase Mascota en un diagrama UML con sus atributos y métodos.

## Explicación

### Clase y objeto

La **clase** es el molde (la descripción); el **objeto** es una instancia concreta creada con `new`. “Estudiante” es una clase; Laura, con código 2027101, es un objeto.

### Atributos y métodos

Los atributos guardan el **estado** del objeto (nombre, saldo). Los métodos definen su **comportamiento** (depositar, matricular). Cada objeto tiene sus propios valores de atributos.

### Referencias

Una variable de tipo objeto guarda una **referencia** (dirección) al objeto, no el objeto. Si haces `b = a`, ambas variables apuntan al mismo objeto.

### UML

El diagrama de clases tiene tres compartimentos: nombre, atributos y operaciones. `+` público, `−` privado, `#` protegido.

## Diagrama: Clase y objetos

La clase es el molde; los objetos son las galletas que salen del molde.

```mermaid
classDiagram
  class Estudiante {
    String codigo
    String nombre
    double promedio
    matricular(String materia) void
    estaEnRiesgo() boolean
  }
  note for Estudiante "laura = new Estudiante(); andres = new Estudiante()<br>Dos objetos, misma clase, distintos datos"
```

## Código de ejemplo

```java
public class Celular {
    String marca;
    String modelo;
    int bateria;          // porcentaje

    void cargar(int minutos) {
        bateria = Math.min(100, bateria + minutos / 2);
    }
    String estado() {
        return marca + " " + modelo + " (" + bateria + " %)";
    }
}

public class App {
    public static void main(String[] args) {
        Celular c1 = new Celular();
        c1.marca = "Xiaomi"; c1.modelo = "Redmi 13"; c1.bateria = 20;
        Celular c2 = new Celular();
        c2.marca = "Samsung"; c2.modelo = "A55"; c2.bateria = 80;
        c1.cargar(60);
        System.out.println(c1.estado());   // Xiaomi Redmi 13 (50 %)
        System.out.println(c2.estado());
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Mi primera clase

Crea la clase Mascota y dos objetos.

```java
public class Mascota {
    String nombre;
    String especie;
    int edad;

    void presentarse() {
        System.out.println("Soy " + nombre + ", un " + especie + " de " + edad + " años");
    }
    void cumplirAnios() { edad++; }
}

public class Main {
    public static void main(String[] args) {
        Mascota m1 = new Mascota();
        m1.nombre = "Luna"; m1.especie = "gato"; m1.edad = 3;
        Mascota m2 = new Mascota();
        m2.nombre = "Toby"; m2.especie = "perro"; m2.edad = 5;
        m1.cumplirAnios();
        m1.presentarse();
        m2.presentarse();
    }
}
```

Salida / resultado:

```text
Soy Luna, un gato de 4 años
Soy Toby, un perro de 5 años
```

**Por qué funciona:** cada objeto guarda sus propios atributos: cambiar la edad de m1 no afecta a m2.

### Ejemplo 2: Referencias

Dos variables pueden apuntar al mismo objeto.

```java
Mascota a = new Mascota();
a.nombre = "Luna";
Mascota b = a;          // b apunta al MISMO objeto
b.nombre = "Kira";
System.out.println(a.nombre);
```

Salida / resultado:

```text
Kira
```

**Por qué funciona:** new crea un objeto; la asignación solo copia la referencia.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Identifica atributos y métodos de la clase Celular.

<details><summary>Ver solución</summary>

Atributos: marca, modelo, batería, número. Métodos: llamar, cargar, enviarMensaje.

</details>

2. Crea la clase Libro con título, autor y páginas, y un método que muestre sus datos.

<details><summary>Ver solución</summary>

Clase con tres atributos y un método `void mostrar()`.

</details>

3. ¿Qué valor tiene un atributo int y uno String si no se asignan?

<details><summary>Ver solución</summary>

0 y null.

</details>

### Intermedio

4. Clase CuentaBancaria con titular y saldo, y métodos depositar y retirar (sin permitir saldo negativo).

<details><summary>Ver solución</summary>

`boolean retirar(double v) { if (v  saldo) return false; saldo -= v; return true; }`

</details>

5. Clase Rectangulo con base y altura y métodos area() y perimetro(). Crea tres rectángulos y muestra cuál tiene mayor área.

<details><summary>Ver solución</summary>

Crea un arreglo de Rectangulo y busca el máximo por area().

</details>

6. Dibuja el diagrama de clases de Producto (código, nombre, precio, stock) con los métodos vender(cantidad) y reponer(cantidad).

<details><summary>Ver solución</summary>

Caja con tres compartimentos: nombre, atributos, métodos.

</details>

### Avanzado

7. Clase Reloj con hora, minuto y segundo y un método tic() que avance un segundo (con cambio de minuto, hora y día).

<details><summary>Ver solución</summary>

En tic: segundo++; si llega a 60, segundo = 0 y minuto++; igual con minuto y hora (24 → 0).

</details>

8. Modela una biblioteca con las clases Libro y Usuario: un usuario puede tener hasta 3 libros prestados.

<details><summary>Ver solución</summary>

Usuario tiene un arreglo Libro[3] y un contador; prestar(Libro) verifica el límite y que el libro esté disponible.

</details>

## Taller en clase

1. Identifica clases, atributos y métodos en este enunciado: “Una biblioteca presta libros a sus usuarios; cada préstamo tiene fecha de inicio y de devolución”.
2. Implementa la clase `Libro` (título, autor, año, disponible) con un método `prestar()` y otro `devolver()`.
3. Crea tres objetos `Libro` en `main`, presta dos y muestra el estado de todos.
4. Dibuja el diagrama de clases de `Libro` y `Usuario`.

## Reto de la semana

¿Qué imprime este código y por qué? `Celular a = new Celular(); a.bateria = 10; Celular b = a; b.bateria = 90; System.out.println(a.bateria);`

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 9.2 y 9.3.

## Videos y recursos

- [Buscar en YouTube: clases y objetos java poo explicacion](https://www.youtube.com/results?search_query=clases+y+objetos+java+poo+explicacion)
- [Buscar en YouTube: diagrama de clases uml tutorial](https://www.youtube.com/results?search_query=diagrama+de+clases+uml+tutorial)
- [Buscar en YouTube: clases y objetos java explicacion](https://www.youtube.com/results?search_query=clases+y+objetos+java+explicacion)
- [Buscar en YouTube: programacion orientada a objetos java desde cero](https://www.youtube.com/results?search_query=programacion+orientada+a+objetos+java+desde+cero)
