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

## Explicación

### Constructor

Método especial con el **mismo nombre de la clase** y sin tipo de retorno. Se ejecuta con `new` y deja el objeto en un estado válido. Si no escribes ninguno, Java crea uno vacío por defecto.

### this y sobrecarga

`this.nombre = nombre` distingue el atributo del parámetro. Puedes tener varios constructores con distintos parámetros (sobrecarga) y uno puede llamar a otro con `this(...)`.

### Modificadores de acceso

`private`: solo dentro de la clase. Sin modificador: dentro del paquete. `protected`: paquete y subclases. `public`: desde cualquier lugar.

### Encapsulamiento

Los atributos son `private` y se accede a ellos mediante métodos `get` y `set`. Así la clase controla las reglas: un saldo no puede ser negativo, una nota debe estar entre 0 y 5.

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
