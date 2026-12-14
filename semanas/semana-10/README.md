# Semana 10: Manejo de excepciones: throw, throws, finally y excepciones propias

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Lanzar, propagar y crear tus propias excepciones; liberar recursos con finally y try-with-resources.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-10

## Objetivos

- Lanzar excepciones con `throw` y declararlas con `throws`.
- Usar `finally` y try-with-resources.
- Crear clases de excepción propias del negocio.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Quién debe manejar el error: el método o quien lo llama? |
| 40 min | throw, throws, propagación, finally |
| 50 min | Taller: excepciones del proyecto |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Excepciones personalizadas y try-with-resources con archivos |
| 60 min | Taller: leer y escribir un archivo CSV |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Reglas de negocio:** “No se puede retirar más del saldo” o “la cédula ya está registrada” son reglas del negocio: se expresan con excepciones propias como SaldoInsuficienteException.
- **Cerrar recursos:** Archivos, conexiones a la base de datos y sockets deben cerrarse siempre, haya error o no: para eso existen finally y try-with-resources.

## Material de clase

- [Taller: métodos, funciones y excepciones](../../material/semana-10/taller-metodos-y-excepciones.pdf) (PDF, 4.0 MB)
- [Laboratorio: interfaces y manejo de excepciones](../../material/semana-10/laboratorio-interfaces-y-excepciones.pdf) (PDF, 0.4 MB)
- [Video: interfaces y excepciones](../../material/semana-10/interfaces-y-excepciones.mp4) (video, 31.1 MB)
- [Video caso 6: agenda de contactos](../../material/semana-10/excepciones-caso-06.mp4) (video, 5.0 MB)
- [Video caso 7: reporte de asistencia](../../material/semana-10/excepciones-caso-07.mp4) (video, 4.8 MB)
- [Video caso 8: venta de boletas de cine](../../material/semana-10/excepciones-caso-08.mp4) (video, 5.4 MB)
- [Video caso 9: cálculo de edad](../../material/semana-10/excepciones-caso-09.mp4) (video, 4.3 MB)
- [Video caso 10: cargador de configuración](../../material/semana-10/excepciones-caso-10.mp4) (video, 6.4 MB)

## Programa completo en Java: Tienda en línea con excepciones propias

Una tienda con dos excepciones propias: StockInsuficienteException (verificada) y CuponInvalidoException (no verificada). vender() las lanza con throw y declara la verificada con throws; la compra las atrapa con varios catch, y el bloque finally registra cada intento, salga bien o mal.

![Tienda en línea con excepciones propias](../../java/semana-10/TiendaExcepciones.png)

Código: [TiendaExcepciones.java](../../java/semana-10/TiendaExcepciones.java)

Para ejecutarlo: `java TiendaExcepciones.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Crea la excepción ProductoAgotadoException y lánzala cuando las unidades lleguen a 0.
2. Agrega un carrito con varios productos y deshaz toda la compra si uno falla.
3. Usa try-with-resources para guardar el registro en un archivo de texto.
4. Explica cuándo conviene una excepción verificada y cuándo una no verificada.

## Explicación

### throw

`throw new IllegalArgumentException("Monto negativo");` lanza una excepción cuando detectas un estado inválido. Es la forma correcta de que un setter o constructor rechace datos.

### throws

Declara que un método puede lanzar una excepción verificada y deja que la maneje quien lo llama: `void leer() throws IOException`.

### finally y try-with-resources

`finally` se ejecuta siempre, haya o no excepción. Con `try (var br = new BufferedReader(...))` el recurso se cierra solo al terminar.

### Excepciones propias

`class SaldoInsuficienteException extends Exception` comunica un error del dominio con un nombre claro. Hereda de `Exception` (verificada) o de `RuntimeException` (no verificada).

## Diagrama: Propagación de una excepción

Si un método no atrapa la excepción, esta sube al método que lo llamó.

```mermaid
sequenceDiagram
  participant M as main
  participant S as Servicio
  participant C as Cuenta
  M->>S: transferir(a, b, 900000)
  S->>C: retirar(900000)
  C--xS: throw SaldoInsuficienteException
  S--xM: la excepción sube (throws)
  M->>M: catch: muestra el mensaje
```

## Código de ejemplo

```java
public class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(double faltante) {
        super(String.format("Saldo insuficiente: faltan $%,.0f", faltante));
    }
}

public class Cuenta {
    private double saldo;
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) throw new IllegalArgumentException("Monto inválido");
        if (monto > saldo) throw new SaldoInsuficienteException(monto - saldo);
        saldo -= monto;
    }
}

// Uso
try (var lector = new java.io.BufferedReader(new java.io.FileReader("movimientos.csv"))) {
    String linea;
    while ((linea = lector.readLine()) != null) {
        cuenta.retirar(Double.parseDouble(linea));
    }
} catch (SaldoInsuficienteException e) {
    System.out.println(e.getMessage());
} catch (java.io.IOException e) {
    System.out.println("No se pudo leer el archivo");
} finally {
    System.out.println("Proceso terminado");
}
```

## Ejemplos resueltos

### Ejemplo 1: Excepción propia

Una excepción verificada para el saldo insuficiente.

```java
public class SaldoInsuficienteException extends Exception {
    private final double faltante;
    public SaldoInsuficienteException(double faltante) {
        super("Saldo insuficiente: faltan $" + faltante);
        this.faltante = faltante;
    }
    public double getFaltante() { return faltante; }
}

public class Cuenta {
    private double saldo;
    public void retirar(double v) throws SaldoInsuficienteException {
        if (v <= 0) throw new IllegalArgumentException("Valor inválido");
        if (v > saldo) throw new SaldoInsuficienteException(v - saldo);
        saldo -= v;
    }
}
// try { c.retirar(900000); }
// catch (SaldoInsuficienteException e) { System.out.println(e.getMessage()); }
```

Salida / resultado:

```text
Saldo insuficiente: faltan $400000.0
```

**Por qué funciona:** throw lanza; throws avisa en la firma que el método puede lanzarla y obliga a quien lo llama a manejarla.

### Ejemplo 2: try-with-resources

El recurso se cierra solo al terminar.

```java
try (BufferedReader br = Files.newBufferedReader(Path.of("notas.txt"))) {
    String linea;
    while ((linea = br.readLine()) != null) System.out.println(linea);
} catch (IOException e) {
    System.out.println("No se pudo leer: " + e.getMessage());
} finally {
    System.out.println("Fin de la lectura");
}
```

**Por qué funciona:** finally se ejecuta siempre; el recurso declarado en el paréntesis del try se cierra automáticamente.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Diferencia entre throw y throws.

<details><summary>Ver solución</summary>

throw lanza una excepción en el código; throws la declara en la firma del método.

</details>

2. ¿Cuándo se ejecuta finally?

<details><summary>Ver solución</summary>

Siempre: haya o no excepción, incluso si hay un return en el try.

</details>

3. ¿De qué clase heredas para crear una excepción verificada y de cuál para una no verificada?

<details><summary>Ver solución</summary>

Exception y RuntimeException.

</details>

### Intermedio

4. Crea CedulaDuplicadaException y úsala en un registro de usuarios que guarda las cédulas en un HashSet.

<details><summary>Ver solución</summary>

`if (!cedulas.add(c)) throw new CedulaDuplicadaException(c);`

</details>

5. Crea EdadInvalidaException (no verificada) y lánzala si la edad está fuera de 0 a 120.

<details><summary>Ver solución</summary>

`class EdadInvalidaException extends RuntimeException { … }`

</details>

6. Encadena excepciones: atrapa una IOException y lanza una DatosException con la causa original.

<details><summary>Ver solución</summary>

`throw new DatosException("No se cargó la configuración", e);`

</details>

### Avanzado

7. Sistema de venta de boletas: excepciones SillaOcupadaException y FuncionLlenaException; el menú las maneja sin cerrarse.

<details><summary>Ver solución</summary>

Cada operación del menú va en un try con catch por tipo.

</details>

8. Escribe un método que lea un archivo de configuración clave=valor y lance ConfiguracionException con el número de línea si una línea está mal escrita.

<details><summary>Ver solución</summary>

Lleva un contador de línea y valida con `linea.contains("=")`.

</details>

## Taller en clase

1. Crea `NotaInvalidaException` y lánzala desde el setter de nota de `Estudiante`.
2. Escribe un método que lea un archivo CSV de estudiantes con try-with-resources.
3. Muestra con un ejemplo que `finally` se ejecuta incluso si hay un `return` dentro del try.
4. Identifica dos errores de tu proyecto que deban ser excepciones propias e impleméntalas.

## Reto de la semana

Encadena excepciones: captura una `NumberFormatException` y lanza tu excepción propia pasando la original como causa (`super(mensaje, causa)`).

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 12.4 a 12.6.

## Videos y recursos

- [Buscar en YouTube: throw throws finally java](https://www.youtube.com/results?search_query=throw+throws+finally+java)
- [Buscar en YouTube: excepciones personalizadas java](https://www.youtube.com/results?search_query=excepciones+personalizadas+java)
- [Buscar en YouTube: crear excepciones personalizadas java](https://www.youtube.com/results?search_query=crear+excepciones+personalizadas+java)
- [Buscar en YouTube: try with resources finally java](https://www.youtube.com/results?search_query=try+with+resources+finally+java)
