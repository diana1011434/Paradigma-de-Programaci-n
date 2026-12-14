# Semana 4: Constantes y miembros estáticos

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Lo que pertenece a la clase y no a cada objeto: static, final y clases utilitarias.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-4

## Objetivos

- Diferenciar miembros de instancia y miembros de clase (`static`).
- Declarar constantes con `static final`.
- Diseñar métodos utilitarios estáticos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Pregunta: ¿cuántas cuentas se han creado en el banco? |
| 40 min | static: atributos y métodos de clase; final |
| 50 min | Laboratorio: contador de objetos |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 30 min | Clases utilitarias: Math, Arrays; el método main |
| 65 min | Taller |
| 15 min | Quiz |

## Explicación

### static

Un atributo `static` existe **una sola vez** para toda la clase y lo comparten todos los objetos. Un método `static` se llama con el nombre de la clase: `Math.sqrt(9)`.

### Restricción

Un método estático no puede usar atributos de instancia ni `this`, porque no se ejecuta sobre un objeto concreto. Por eso `main` no puede llamar directamente métodos no estáticos.

### final

Una variable `final` no cambia después de asignarse. Las constantes de clase se escriben `public static final double IVA = 0.19;` en MAYÚSCULAS.

### Cuándo usar static

Contadores globales, constantes, métodos que no dependen del estado de un objeto (conversiones, validaciones, fábricas).

## Código de ejemplo

```java
public class Producto {
    public static final double IVA = 0.19;   // constante de clase
    private static int creados = 0;          // compartido por todos

    private final String codigo;             // no cambia después de construir
    private double precio;

    public Producto(double precio) {
        creados++;
        this.codigo = "P-" + String.format("%03d", creados);
        this.precio = precio;
    }
    public double precioConIva() { return precio * (1 + IVA); }
    public String getCodigo() { return codigo; }
    public static int getCreados() { return creados; }

    public static void main(String[] args) {
        Producto a = new Producto(10000), b = new Producto(25000);
        System.out.println(b.getCodigo() + " " + b.precioConIva());
        System.out.println("Productos creados: " + Producto.getCreados());   // 2
    }
}
```

## Taller en clase

1. Agrega a `Estudiante` un contador estático y un código automático “EST-001”, “EST-002”…
2. Crea la clase utilitaria `Validador` con métodos estáticos `esCorreo`, `esCelular` (10 dígitos que empiezan por 3) y `esNota`.
3. Explica por qué este código no compila: `static void f() { System.out.println(this.nombre); }`
4. Declara las constantes de un parqueadero (tarifa por minuto, tarifa plena) y úsalas en una clase `Tiquete`.

## Reto de la semana

Implementa el patrón Singleton para una clase `Configuracion` que solo puede tener una instancia.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 2.7 y 9.7.

## Videos y recursos

- [Buscar en YouTube: static en java explicacion atributos metodos](https://www.youtube.com/results?search_query=static+en+java+explicacion+atributos+metodos)
- [Buscar en YouTube: patron singleton java](https://www.youtube.com/results?search_query=patron+singleton+java)
