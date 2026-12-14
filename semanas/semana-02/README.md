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

## Explicación

### Clase y objeto

La **clase** es el molde (la descripción); el **objeto** es una instancia concreta creada con `new`. “Estudiante” es una clase; Laura, con código 2027101, es un objeto.

### Atributos y métodos

Los atributos guardan el **estado** del objeto (nombre, saldo). Los métodos definen su **comportamiento** (depositar, matricular). Cada objeto tiene sus propios valores de atributos.

### Referencias

Una variable de tipo objeto guarda una **referencia** (dirección) al objeto, no el objeto. Si haces `b = a`, ambas variables apuntan al mismo objeto.

### UML

El diagrama de clases tiene tres compartimentos: nombre, atributos y operaciones. `+` público, `−` privado, `#` protegido.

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
