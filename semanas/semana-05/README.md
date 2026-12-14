# Semana 5: Herencia

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Reutilizar y especializar: superclases, subclases, extends y super.

**Parcial 1 · Entrega 1 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-5

## Objetivos

- Modelar relaciones “es un” con herencia.
- Usar `extends`, `super` y el modificador `protected`.
- Demostrar lo aprendido en el primer parcial y en la entrega 1 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Taxonomía: Persona → Estudiante, Docente |
| 40 min | extends, super(), protected, Object |
| 50 min | Taller: jerarquía de empleados |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## ¿Dónde se usa esto?

- **Empleados de una empresa:** Gerente, Vendedor y Desarrollador son Empleados: comparten nombre y salario, pero cada uno agrega lo suyo. Heredar evita copiar código.
- **Vehículos:** Carro, Moto y Bus heredan de Vehiculo en un sistema de parqueaderos o de peajes.
- **Componentes gráficos:** En JavaFX, Button hereda de Control, que hereda de Node: por eso todos los nodos pueden moverse o ocultarse.

## Material de clase

- [Sistema de concesionario de vehículos en Java](../../material/semana-05/concesionario-herencia.pdf) (PDF, 2.3 MB)
- [El reino de Objetolandia: los 4 pilares en una historia](../../material/semana-05/objetolandia.pdf) (PDF, 3.9 MB)

## Programa completo en Java: Carrera de vehículos con herencia

Una carrera donde Carro, Moto y Bicicleta heredan de Vehiculo (extends). Todos comparten nombre, posición y avanzar(); cada subclase llama a super(...) en su constructor, agrega sus propios atributos (combustible, cilindraje, cansancio) y cambia cómo avanza y cómo se dibuja.

![Carrera de vehículos con herencia](../../java/semana-05/CarreraHerencia.png)

Código: [CarreraHerencia.java](../../java/semana-05/CarreraHerencia.java)

Para ejecutarlo: `java CarreraHerencia.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la subclase Camion, más lenta pero que no se cansa ni gasta combustible.
2. Agrega una parada en los pits para que el carro recargue combustible.
3. Dibuja el diagrama de clases con la jerarquía y los atributos de cada una.
4. Haz que Vehiculo sea abstracta y explica qué métodos deberían ser abstractos.

## Explicación

### ¿Qué es heredar?

Una subclase **es un tipo de** su superclase y recibe sus atributos y métodos. `class Estudiante extends Persona`. En Java solo se hereda de **una** clase.

### super

`super(...)` llama al constructor del padre y debe ser la primera línea del constructor hijo. `super.metodo()` llama a la versión del padre.

### protected

Los miembros `protected` los ven las subclases y el paquete. Aun así, encapsular con `private` y usar getters suele ser más seguro.

### Object

Toda clase hereda de `java.lang.Object`: por eso todos los objetos tienen `toString()`, `equals()` y `hashCode()`.

## Diagrama: Jerarquía de herencia

La flecha con triángulo vacío significa “es un”: un Vendedor ES UN Empleado.

```mermaid
classDiagram
  class Empleado {
    #String nombre
    #double salarioBase
    +calcularSalario() double
  }
  class Vendedor {
    -double ventas
    +calcularSalario() double
  }
  class Gerente {
    -double bono
    +calcularSalario() double
  }
  Empleado <|-- Vendedor
  Empleado <|-- Gerente
```

## Código de ejemplo

```java
public class Persona {
    protected String nombre;
    protected String documento;
    public Persona(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }
    public String presentarse() { return "Soy " + nombre; }
}

public class Estudiante extends Persona {
    private String programa;
    public Estudiante(String nombre, String documento, String programa) {
        super(nombre, documento);     // primero el padre
        this.programa = programa;
    }
    public String getPrograma() { return programa; }
}

public class Docente extends Persona {
    private int horasSemana;
    public Docente(String nombre, String documento, int horas) {
        super(nombre, documento);
        this.horasSemana = horas;
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Herencia con super

Vendedor hereda de Empleado y agrega comisión del 5 % sobre las ventas.

```java
public class Empleado {
    protected String nombre;
    protected double salarioBase;
    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }
    public double calcularSalario() { return salarioBase; }
}

public class Vendedor extends Empleado {
    private double ventas;
    public Vendedor(String nombre, double salarioBase, double ventas) {
        super(nombre, salarioBase);          // llama al constructor del padre
        this.ventas = ventas;
    }
    @Override
    public double calcularSalario() { return super.calcularSalario() + ventas * 0.05; }
}
// new Vendedor("Camilo", 2_000_000, 10_000_000).calcularSalario() -> 2500000.0
```

Salida / resultado:

```text
2500000.0
```

**Por qué funciona:** super(...) inicializa la parte heredada; super.calcularSalario() reutiliza el cálculo del padre.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué palabra se usa en Java para heredar? ¿Se puede heredar de dos clases?

<details><summary>Ver solución</summary>

extends. No: Java solo permite herencia simple de clases.

</details>

2. Identifica la superclase en: Perro, Gato, Animal, Vaca.

<details><summary>Ver solución</summary>

Animal.

</details>

3. ¿Qué hace super(...) y dónde debe ir?

<details><summary>Ver solución</summary>

Llama al constructor de la superclase; debe ser la primera instrucción del constructor.

</details>

### Intermedio

4. Crea Vehiculo (placa, marca) y sus hijas Carro (puertas) y Moto (cilindraje) con un método descripcion().

<details><summary>Ver solución</summary>

Cada hija llama a super(placa, marca) y sobrescribe descripcion() agregando su dato.

</details>

5. Gerente hereda de Empleado y su salario es el base más un bono. Escríbelo.

<details><summary>Ver solución</summary>

`@Override public double calcularSalario() { return super.calcularSalario() + bono; }`

</details>

6. ¿Qué es la relación “es un”? Da un ejemplo correcto y uno incorrecto de herencia.

<details><summary>Ver solución</summary>

Correcto: Estudiante es una Persona. Incorrecto: Carro hereda de Motor (un carro TIENE un motor: eso es composición).

</details>

### Avanzado

7. Modela la nómina: Empleado, Vendedor, Gerente y Practicante (sin prestaciones). Calcula la nómina total de un arreglo de Empleado.

<details><summary>Ver solución</summary>

Recorre `Empleado[]` y suma calcularSalario(): cada objeto usa su propia versión (polimorfismo, semana 7).

</details>

8. Compara herencia y composición diseñando Carro con Motor y Llanta. ¿Por qué se dice “prefiere composición”?

<details><summary>Ver solución</summary>

Carro tiene atributos Motor y Llanta[4]. La composición es más flexible: puedes cambiar el motor sin cambiar la jerarquía.

</details>

## Taller en clase

1. Diseña la jerarquía `Empleado` → `EmpleadoPlanta`, `Contratista`, `Practicante`; dibuja el diagrama UML.
2. Implementa las clases con constructores que usen `super`.
3. Crea un objeto de cada clase y muestra sus datos.
4. ¿Herencia o no? Justifica: Carro–Motor, Gato–Animal, Cuenta de ahorros–Cuenta, Estudiante–Curso.

## Reto de la semana

Agrega a la jerarquía de empleados un nivel más (por ejemplo, `Gerente extends EmpleadoPlanta`) y verifica el orden en que se ejecutan los constructores imprimiendo un mensaje en cada uno.

## Evidencia de aprendizaje

Parcial del primer corte. Primera entrega del proyecto (sustentación en la sesión 2).

## Lectura

Liang (2014), secciones 11.1 a 11.3.

## Videos y recursos

- [Buscar en YouTube: herencia java extends super explicacion](https://www.youtube.com/results?search_query=herencia+java+extends+super+explicacion)
- [Buscar en YouTube: herencia en java extends super](https://www.youtube.com/results?search_query=herencia+en+java+extends+super)
- [Buscar en YouTube: herencia vs composicion](https://www.youtube.com/results?search_query=herencia+vs+composicion)
