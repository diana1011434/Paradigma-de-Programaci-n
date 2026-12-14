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

## Explicación

### ¿Qué es heredar?

Una subclase **es un tipo de** su superclase y recibe sus atributos y métodos. `class Estudiante extends Persona`. En Java solo se hereda de **una** clase.

### super

`super(...)` llama al constructor del padre y debe ser la primera línea del constructor hijo. `super.metodo()` llama a la versión del padre.

### protected

Los miembros `protected` los ven las subclases y el paquete. Aun así, encapsular con `private` y usar getters suele ser más seguro.

### Object

Toda clase hereda de `java.lang.Object`: por eso todos los objetos tienen `toString()`, `equals()` y `hashCode()`.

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
