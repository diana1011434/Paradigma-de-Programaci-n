# Semana 11: Semana de receso: repaso autónomo

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Semana sin clase presencial según el calendario académico. Repasa POO y avanza en el proyecto.

**Receso**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-11

## Objetivos

- Consolidar los cuatro pilares de la POO: abstracción, encapsulamiento, herencia y polimorfismo.
- Adelantar la entrega 2 del proyecto.
- Instalar y probar JavaFX para la siguiente semana.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| Libre | Repasa los quices de las semanas 5 a 10 |
| Libre | Haz el reto de la semana 7 si no lo terminaste |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| Libre | Reunión de equipo: plan de la entrega 2 |
| Libre | Ejecuta un “Hola mundo” en JavaFX |

## ¿Dónde se usa esto?

- **Integrar antes de la interfaz gráfica:** Lo que sigue (JavaFX) usa todo lo anterior: clases, herencia, interfaces y excepciones. Esta semana repasas para llegar sin vacíos.

## Explicación

### Los cuatro pilares

**Abstracción**: modelar solo lo relevante. **Encapsulamiento**: proteger el estado. **Herencia**: reutilizar y especializar. **Polimorfismo**: una interfaz, muchas formas.

### Autoevaluación

Debes poder explicar sin mirar: diferencia entre clase abstracta e interfaz; por qué se ponen los atributos private; qué es el enlace dinámico; qué hace finally.

## Diagrama: Mapa de POO

```mermaid
mindmap
  root((POO en Java))
    Clases y objetos
      Atributos
      Métodos
      Constructores
    Pilares
      Encapsulamiento
      Herencia
      Polimorfismo
      Abstracción
    Contratos
      Clases abstractas
      Interfaces
    Robustez
      Excepciones
      Excepciones propias
```

## Ejercicios de práctica (6)

Intenta cada uno antes de abrir la solución.

### Básico

1. Nombra los cuatro pilares de la POO y da un ejemplo de cada uno.

<details><summary>Ver solución</summary>

Encapsulamiento (saldo privado), herencia (Vendedor extiende Empleado), polimorfismo (calcularSalario distinto), abstracción (Figura abstracta).

</details>

2. ¿Qué imprime un objeto sin toString sobrescrito?

<details><summary>Ver solución</summary>

El nombre de la clase, una @ y un código hash, por ejemplo Estudiante@1b6d3586.

</details>

### Intermedio

3. Diseña el diagrama de clases de un parqueadero: Vehiculo (abstracta), Carro, Moto, Ticket y Parqueadero.

<details><summary>Ver solución</summary>

Parqueadero tiene una lista de Ticket; Ticket tiene un Vehiculo; Carro y Moto heredan de Vehiculo y calculan su tarifa.

</details>

4. Implementa el parqueadero con una excepción ParqueaderoLlenoException.

<details><summary>Ver solución</summary>

Lánzala cuando la lista de tickets activos llegue a la capacidad.

</details>

### Avanzado

5. Implementa un restaurante: Plato (abstracta), Entrada, Fuerte, Postre; Pedido con lista de platos; interfaz Facturable; excepción PlatoAgotadoException.

<details><summary>Ver solución</summary>

Integra los cuatro pilares y una excepción propia; prueba con un main.

</details>

6. Revisa el código de tu proyecto con esta lista: ¿atributos privados?, ¿constructores que validan?, ¿herencia “es un”?, ¿excepciones con mensajes claros?

<details><summary>Ver solución</summary>

Corrige lo que falte antes de la entrega 2.

</details>

## Taller en clase

1. Haz un mapa conceptual con los cuatro pilares y un ejemplo de tu proyecto para cada uno.
2. Revisa el diagrama de clases del proyecto y actualízalo.
3. Instala JavaFX y ejecuta una ventana con un botón.

## Evidencia de aprendizaje

No hay evaluación esta semana.

## Trabajo autónomo

Dedica al menos 4 horas: 2 a repasar y 2 al proyecto.

## Videos y recursos

- [OpenJFX: primeros pasos](https://openjfx.io/openjfx-docs/)
- [Buscar en YouTube: cuatro pilares programacion orientada a objetos](https://www.youtube.com/results?search_query=cuatro+pilares+programacion+orientada+a+objetos)
- [Buscar en YouTube: pilares de la programacion orientada a objetos](https://www.youtube.com/results?search_query=pilares+de+la+programacion+orientada+a+objetos)
