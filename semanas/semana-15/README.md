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

## Explicación

### Paneles

`VBox`/`HBox`: en columna o fila. `BorderPane`: arriba, abajo, izquierda, derecha y centro (ideal para la ventana principal). `GridPane`: formularios en filas y columnas. `FlowPane`: se acomoda en varias líneas. `StackPane`: uno encima de otro.

### Combinar

Una interfaz real anida paneles: un `BorderPane` con un `HBox` de botones arriba y un `GridPane` de formulario en el centro.

### Coordenadas

El origen (0, 0) está en la esquina **superior izquierda**; y crece hacia abajo. Las figuras se ubican en un `Pane`, que no reacomoda sus hijos.

### Figuras

`new Circle(x, y, r)`, `new Rectangle(x, y, ancho, alto)`, `new Line(x1, y1, x2, y2)`, `new Polygon(x1, y1, x2, y2, …)`. `setFill` rellena, `setStroke` colorea el borde.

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
