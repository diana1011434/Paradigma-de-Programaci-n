# Semana 9: Excepciones: concepto, jerarquía y manejo

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Qué hacer cuando algo sale mal: try, catch y la jerarquía Throwable.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-9

## Objetivos

- Explicar qué es una excepción y por qué existen.
- Reconocer la jerarquía `Throwable`, `Error`, `Exception`, `RuntimeException`.
- Capturar excepciones con `try` y varios `catch`.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Lluvia de fallas: ¿qué puede salir mal al leer una nota? |
| 40 min | Excepciones, pila de llamadas, jerarquía |
| 50 min | Laboratorio: flujo de try/catch/finally |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Excepciones verificadas y no verificadas |
| 60 min | Taller: programa robusto |
| 15 min | Quiz |

## Explicación

### ¿Qué es una excepción?

Un objeto que representa un evento anormal durante la ejecución: dividir por cero, un índice fuera del arreglo, un archivo que no existe. Si nadie la captura, el programa termina y muestra la traza.

### Jerarquía

`Throwable` se divide en `Error` (problemas graves de la JVM, no se capturan) y `Exception`. Dentro de `Exception`, las `RuntimeException` son no verificadas (errores de programación).

### Verificadas y no verificadas

Las **verificadas** (`IOException`) el compilador obliga a manejarlas o declararlas. Las **no verificadas** (`NullPointerException`, `ArithmeticException`) no.

### try / catch

El código riesgoso va en `try`. Cada `catch` atiende un tipo. Van del más específico al más general: si pones `Exception` primero, los demás nunca se alcanzan.

## Código de ejemplo

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class LeerNota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Nota: ");
            double nota = sc.nextDouble();
            System.out.print("Créditos: ");
            int creditos = sc.nextInt();
            System.out.println("Puntos: " + (int) (nota * 10) / creditos);
        } catch (InputMismatchException e) {
            System.out.println("Escribe un número válido");
        } catch (ArithmeticException e) {
            System.out.println("Los créditos no pueden ser cero");
        } catch (Exception e) {                      // la más general, al final
            System.out.println("Error inesperado: " + e.getMessage());
        }
        System.out.println("El programa continúa");
    }
}
```

## Taller en clase

1. Provoca y anota la traza de: `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`, `NumberFormatException`.
2. Dibuja la jerarquía de las excepciones que provocaste.
3. Haz que el programa de notas pida el dato otra vez hasta que sea válido (try dentro de un ciclo).
4. Ordena correctamente tres bloques catch que el compilador rechaza.

## Reto de la semana

Lee una lista de números separados por comas; ignora los que no sean válidos, informa cuántos se ignoraron y muestra el promedio de los válidos.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 12.1 a 12.3.

## Videos y recursos

- [Buscar en YouTube: excepciones java try catch explicacion](https://www.youtube.com/results?search_query=excepciones+java+try+catch+explicacion)
