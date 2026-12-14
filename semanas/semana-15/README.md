# Semana 15: Paneles (Panes) y figuras (Shapes)

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Organizar la interfaz con paneles de diseño y dibujar con figuras.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-15

## Objetivos

- Escoger el panel adecuado: `Pane`, `HBox`, `VBox`, `BorderPane`, `GridPane`, `FlowPane`, `StackPane`.
- Dibujar con `Line`, `Rectangle`, `Circle`, `Ellipse`, `Polygon` y `Text`.
- Combinar paneles para construir la interfaz del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Boceto en papel de la interfaz del proyecto |
| 40 min | Paneles de diseño y cuándo usar cada uno |
| 50 min | Laboratorio: arma tu escena con distintos paneles |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Shapes: coordenadas, relleno, borde |
| 60 min | Taller: dibujo de una casa o un logo |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Organizar la pantalla:** Los paneles acomodan los controles: un formulario usa GridPane, una app con menú usa BorderPane, una barra de botones usa HBox.
- **Dibujos y gráficos:** Juegos sencillos, diagramas y tableros se dibujan con figuras: Circle, Rectangle, Line, Polygon.

## Material de clase

- [20 ejercicios de JavaFX para practicar](../../material/semana-15/20-ejercicios-javafx.pdf) (PDF, 3.8 MB)

## Programa completo en Java: Reloj analógico con Shapes y Panes

Un reloj analógico hecho solo con figuras: Circle para la esfera, Line para marcas y manecillas, Arc para los segundos, Polygon para la decoración y Text para los números, dentro de un Pane. El resto de la ventana se organiza con BorderPane, VBox, HBox y TilePane, y una Timeline mueve las manecillas cada segundo.

![Reloj analógico con Shapes y Panes](../../java/semana-15/RelojAnalogicoFX.png)

Código: [RelojAnalogicoFX.java](../../java/semana-15/RelojAnalogicoFX.java)

Necesita JavaFX: en Eclipse agrega la librería JavaFX y los argumentos de la máquina virtual `--module-path RUTA/javafx-sdk/lib --add-modules javafx.controls`.

### Retos para ampliar

1. Agrega una alarma: el usuario escribe una hora y el reloj cambia de color cuando llega.
2. Agrega un cronómetro con botones de iniciar, pausar y reiniciar.
3. Usa ZoneId para calcular la hora de las otras ciudades correctamente, con horario de verano.
4. Haz que el reloj cambie de tamaño con la ventana.

## Explicación

### Paneles

`VBox`/`HBox`: en columna o fila. `BorderPane`: arriba, abajo, izquierda, derecha y centro (ideal para la ventana principal). `GridPane`: formularios en filas y columnas. `FlowPane`: se acomoda en varias líneas. `StackPane`: uno encima de otro.

### Combinar

Una interfaz real anida paneles: un `BorderPane` con un `HBox` de botones arriba y un `GridPane` de formulario en el centro.

### Coordenadas

El origen (0, 0) está en la esquina **superior izquierda**; y crece hacia abajo. Las figuras se ubican en un `Pane`, que no reacomoda sus hijos.

### Figuras

`new Circle(x, y, r)`, `new Rectangle(x, y, ancho, alto)`, `new Line(x1, y1, x2, y2)`, `new Polygon(x1, y1, x2, y2, …)`. `setFill` rellena, `setStroke` colorea el borde.

## Diagrama: Paneles más usados

```mermaid
flowchart TD
  P["Paneles"] --> V["VBox: vertical"]
  P --> H["HBox: horizontal"]
  P --> G["GridPane: filas y columnas"]
  P --> B["BorderPane: arriba, abajo, izquierda, derecha, centro"]
  P --> S["StackPane: uno encima de otro"]
  P --> F["FlowPane: fluye y salta de línea"]
  P --> N["Pane: posiciones libres"]
```

## Código de ejemplo

```java
BorderPane root = new BorderPane();

HBox menu = new HBox(8, new Button("Nuevo"), new Button("Guardar"), new Button("Salir"));
menu.setPadding(new Insets(10));
root.setTop(menu);

GridPane form = new GridPane();
form.setHgap(10); form.setVgap(8); form.setPadding(new Insets(10));
form.add(new Label("Nombre"), 0, 0);  form.add(new TextField(), 1, 0);
form.add(new Label("Correo"), 0, 1);  form.add(new TextField(), 1, 1);
root.setCenter(form);

Pane dibujo = new Pane();
Rectangle casa = new Rectangle(20, 60, 80, 60);
casa.setFill(Color.web("#f4effa")); casa.setStroke(Color.web("#4b1f7e"));
Polygon techo = new Polygon(10, 60, 60, 20, 110, 60);
techo.setFill(Color.CORAL);
dibujo.getChildren().addAll(casa, techo);
root.setRight(dibujo);
```

## Ejemplos resueltos

### Ejemplo 1: Formulario con GridPane

Etiquetas en la columna 0 y campos en la columna 1.

```java
GridPane g = new GridPane();
g.setHgap(10); g.setVgap(10); g.setPadding(new Insets(20));
g.add(new Label("Nombre:"), 0, 0);  g.add(new TextField(), 1, 0);
g.add(new Label("Correo:"), 0, 1);  g.add(new TextField(), 1, 1);
g.add(new Label("Programa:"), 0, 2);
g.add(new ComboBox<>(FXCollections.observableArrayList("Sistemas", "Industrial")), 1, 2);
g.add(new Button("Registrar"), 1, 3);
```

Salida / resultado:

```text
Formulario de 4 filas alineado en dos columnas.
```

### Ejemplo 2: Dibujar una casa con figuras

Rectangle, Polygon y Circle sobre un Pane.

```java
Rectangle muro = new Rectangle(100, 150, 200, 140);
muro.setFill(Color.web("#f4effa")); muro.setStroke(Color.web("#4b1f7e"));
Polygon techo = new Polygon(90, 150, 200, 70, 310, 150);
techo.setFill(Color.web("#c73a1f"));
Rectangle puerta = new Rectangle(180, 220, 40, 70);
Circle sol = new Circle(380, 60, 30, Color.GOLD);
Pane p = new Pane(muro, techo, puerta, sol);
```

**Por qué funciona:** en un Pane cada figura se ubica con coordenadas: (0, 0) es la esquina superior izquierda.

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué panel usarías para una barra de botones? ¿Y para un formulario?

<details><summary>Ver solución</summary>

HBox; GridPane.

</details>

2. Dibuja una línea diagonal de (0,0) a (200,200).

<details><summary>Ver solución</summary>

`new Line(0, 0, 200, 200)`

</details>

### Intermedio

3. Calculadora con GridPane de 4 × 4 botones.

<details><summary>Ver solución</summary>

Dos for anidados que crean los botones y los agregan con g.add(boton, columna, fila).

</details>

4. Layout de app con BorderPane: menú arriba, lista a la izquierda, contenido al centro y barra de estado abajo.

<details><summary>Ver solución</summary>

`root.setTop(menu); root.setLeft(lista); root.setCenter(contenido); root.setBottom(estado);`

</details>

5. Dibuja la bandera de Colombia con tres rectángulos (amarillo el doble de alto).

<details><summary>Ver solución</summary>

Alturas 100, 50 y 50 con Color.web de cada franja.

</details>

### Avanzado

6. Tablero de triqui con GridPane de 3 × 3 botones que alternan X y O.

<details><summary>Ver solución</summary>

Una variable turno; cada botón al hacer clic pone el símbolo y se desactiva.

</details>

7. Dibuja un gráfico de barras de las notas de 5 estudiantes con Rectangle (alto proporcional a la nota).

<details><summary>Ver solución</summary>

alto = nota × 40; y = base − alto.

</details>

## Taller en clase

1. Construye la ventana principal de tu proyecto con `BorderPane` y paneles anidados.
2. Formulario de registro con `GridPane` (etiquetas a la izquierda, campos a la derecha).
3. Dibuja una casa con figuras: paredes, techo, puerta y ventanas.
4. Gráfico de barras sencillo: cinco rectángulos cuya altura depende de cinco valores.

## Reto de la semana

Dibuja un reloj analógico con `Circle` y `Line` que muestre la hora actual.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 14.10 a 14.12.

## Videos y recursos

- [Buscar en YouTube: javafx layouts borderpane gridpane vbox](https://www.youtube.com/results?search_query=javafx+layouts+borderpane+gridpane+vbox)
- [Buscar en YouTube: javafx shapes circle rectangle polygon](https://www.youtube.com/results?search_query=javafx+shapes+circle+rectangle+polygon)
- [Buscar en YouTube: javafx layouts gridpane borderpane](https://www.youtube.com/results?search_query=javafx+layouts+gridpane+borderpane)
- [Buscar en YouTube: javafx shapes dibujar](https://www.youtube.com/results?search_query=javafx+shapes+dibujar)
