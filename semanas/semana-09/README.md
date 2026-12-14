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

## ¿Dónde se usa esto?

- **Apps que no se cierran:** Cuando escribes letras en un campo numérico, una buena app muestra un mensaje en lugar de cerrarse: eso es manejo de excepciones.
- **Conexiones:** Leer un archivo que no existe, perder la conexión a la base de datos o a internet son situaciones excepcionales que el programa debe prever.

## Material de clase

- [Excepciones en Java de cero a héroe](../../material/semana-09/excepciones-de-cero-a-heroe.pdf) (PDF, 5.2 MB)
- [Laboratorio: excepciones en Java](../../material/semana-09/laboratorio-excepciones.pdf) (PDF, 0.4 MB)
- [Video caso 1: tienda en línea](../../material/semana-09/excepciones-caso-01.mp4) (video, 4.5 MB)
- [Video caso 2: parqueadero](../../material/semana-09/excepciones-caso-02.mp4) (video, 4.5 MB)
- [Video caso 3: restaurante](../../material/semana-09/excepciones-caso-03.mp4) (video, 4.8 MB)
- [Video caso 4: registro de usuarios](../../material/semana-09/excepciones-caso-04.mp4) (video, 5.0 MB)

## Programa completo en Java: Laboratorio de excepciones

Provoca las excepciones más comunes de Java (NumberFormatException, ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException, ClassCastException, StackOverflowError…) y atrápalas con try-catch. Para cada una se muestra el código, su lugar en la jerarquía, si es verificada o no, el mensaje y la traza de la pila.

![Laboratorio de excepciones](../../java/semana-09/LaboratorioExcepciones.png)

Código: [LaboratorioExcepciones.java](../../java/semana-09/LaboratorioExcepciones.java)

Para ejecutarlo: `java LaboratorioExcepciones.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega un caso que provoque una excepción verificada (IOException al leer un archivo que no existe).
2. Agrega un caso con dos catch y muestra cuál se ejecuta.
3. Cambia el campo dato y encuentra un valor con el que "Convertir texto a número" no falle.
4. Dibuja el árbol de la jerarquía de Throwable con las excepciones del laboratorio.

## Explicación

### ¿Qué es una excepción?

Un objeto que representa un evento anormal durante la ejecución: dividir por cero, un índice fuera del arreglo, un archivo que no existe. Si nadie la captura, el programa termina y muestra la traza.

### Jerarquía

`Throwable` se divide en `Error` (problemas graves de la JVM, no se capturan) y `Exception`. Dentro de `Exception`, las `RuntimeException` son no verificadas (errores de programación).

### Verificadas y no verificadas

Las **verificadas** (`IOException`) el compilador obliga a manejarlas o declararlas. Las **no verificadas** (`NullPointerException`, `ArithmeticException`) no.

### try / catch

El código riesgoso va en `try`. Cada `catch` atiende un tipo. Van del más específico al más general: si pones `Exception` primero, los demás nunca se alcanzan.

## Diagrama: Jerarquía de excepciones

Exception y sus hijas (excepto RuntimeException) son verificadas: el compilador te obliga a manejarlas.

```mermaid
classDiagram
  Throwable <|-- Error
  Throwable <|-- Exception
  Exception <|-- IOException
  Exception <|-- RuntimeException
  RuntimeException <|-- ArithmeticException
  RuntimeException <|-- NullPointerException
  RuntimeException <|-- IllegalArgumentException
  IllegalArgumentException <|-- NumberFormatException
  RuntimeException <|-- ArrayIndexOutOfBoundsException
```

## Diagrama: Flujo de try-catch

```mermaid
flowchart TD
  T["try: instrucciones"] --> Q{"¿ocurre una excepción?"}
  Q -- No --> F["finally (si existe)"]
  Q -- Sí --> C["catch del tipo correspondiente"]
  C --> F
  F --> S["continúa el programa"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Leer un número sin que el programa se caiga

Pide la edad hasta que el usuario escriba un número válido.

```java
Scanner sc = new Scanner(System.in);
int edad = -1;
while (edad < 0) {
    System.out.print("Edad: ");
    try {
        edad = Integer.parseInt(sc.nextLine().trim());
        if (edad < 0) System.out.println("No puede ser negativa");
    } catch (NumberFormatException e) {
        System.out.println("Escribe solo números");
    }
}
System.out.println("Edad registrada: " + edad);
```

Salida / resultado:

```text
Edad: veinte
Escribe solo números
Edad: 20
Edad registrada: 20
```

**Por qué funciona:** el catch atrapa el error de conversión y el ciclo vuelve a preguntar.

### Ejemplo 2: Varios catch

Del más específico al más general.

```java
try {
    int[] a = new int[3];
    int i = Integer.parseInt(args[0]);
    a[i] = 10 / i;
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Índice fuera del arreglo: " + e.getMessage());
} catch (ArithmeticException e) {
    System.out.println("División por cero");
} catch (Exception e) {
    System.out.println("Error inesperado: " + e);
}
```

**Por qué funciona:** si Exception estuviera primero, atraparía todo y los otros catch nunca se usarían (el compilador no lo permite).

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué excepción lanza: `Integer.parseInt("12a")`, `10 / 0`, `String s = null; s.length()`, `new int[2][5]` accediendo a [2][0]?

<details><summary>Ver solución</summary>

NumberFormatException, ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException.

</details>

2. ¿Qué diferencia hay entre un error de compilación y una excepción?

<details><summary>Ver solución</summary>

El de compilación impide ejecutar; la excepción ocurre durante la ejecución.

</details>

3. ¿Las excepciones de RuntimeException son verificadas?

<details><summary>Ver solución</summary>

No. El compilador no obliga a atraparlas.

</details>

### Intermedio

4. Divide dos números leídos por teclado manejando entrada inválida y división por cero.

<details><summary>Ver solución</summary>

Dos catch: NumberFormatException y ArithmeticException.

</details>

5. Recorre un arreglo de String con números y suma solo los válidos, contando cuántos estaban mal.

<details><summary>Ver solución</summary>

try/catch dentro del for: el catch incrementa el contador de errores.

</details>

6. ¿Qué imprime e.getMessage() y qué imprime e.printStackTrace()?

<details><summary>Ver solución</summary>

El mensaje corto del error; la traza completa con la línea donde ocurrió.

</details>

### Avanzado

7. Calculadora de consola que nunca se cierra por errores del usuario y muestra un mensaje claro en cada caso.

<details><summary>Ver solución</summary>

Ciclo principal con try/catch alrededor de la lectura y el cálculo.

</details>

8. Lee un archivo de texto con notas (una por línea) y calcula el promedio, manejando archivo inexistente y líneas inválidas.

<details><summary>Ver solución</summary>

`Files.readAllLines(Path.of(…))` lanza IOException (verificada): debes atraparla o declararla.

</details>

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
- [Buscar en YouTube: excepciones en java try catch](https://www.youtube.com/results?search_query=excepciones+en+java+try+catch)
- [Buscar en YouTube: jerarquia de excepciones java](https://www.youtube.com/results?search_query=jerarquia+de+excepciones+java)
