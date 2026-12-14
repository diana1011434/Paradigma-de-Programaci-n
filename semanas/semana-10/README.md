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

## Explicación

### throw

`throw new IllegalArgumentException("Monto negativo");` lanza una excepción cuando detectas un estado inválido. Es la forma correcta de que un setter o constructor rechace datos.

### throws

Declara que un método puede lanzar una excepción verificada y deja que la maneje quien lo llama: `void leer() throws IOException`.

### finally y try-with-resources

`finally` se ejecuta siempre, haya o no excepción. Con `try (var br = new BufferedReader(...))` el recurso se cierra solo al terminar.

### Excepciones propias

`class SaldoInsuficienteException extends Exception` comunica un error del dominio con un nombre claro. Hereda de `Exception` (verificada) o de `RuntimeException` (no verificada).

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
