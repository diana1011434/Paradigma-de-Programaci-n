# Semana 14: Clases de JavaFX: Color, Font, Image e ImageView

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Dar identidad visual a la interfaz con colores, fuentes e imágenes.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-14

## Objetivos

- Usar `Color` y `Font` para dar formato.
- Mostrar imágenes con `Image` e `ImageView`.
- Organizar los recursos del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Buenas prácticas de diseño de interfaces: contraste y jerarquía |
| 40 min | Color (rgb, web, predefinidos), Font |
| 50 min | Taller: tarjeta de presentación |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Image, ImageView, recursos en el proyecto |
| 60 min | Taller: galería de productos |
| 15 min | Quiz |

## Explicación

### Color

`Color.CORAL`, `Color.rgb(75, 31, 126)`, `Color.web("#4b1f7e")`, con transparencia opcional. Se aplica a figuras con `setFill` y `setStroke`.

### Font

`Font.font("Arial", FontWeight.BOLD, 20)`. Se aplica con `setFont` a `Label`, `Text` y controles.

### Image e ImageView

`Image` carga la imagen (archivo, recurso o URL) y `ImageView` la muestra como nodo. `setFitWidth` y `setPreserveRatio(true)` controlan el tamaño.

### Recursos

Pon las imágenes en la carpeta de recursos y cárgalas con `getClass().getResource("/img/logo.png")`: así funcionan también al empaquetar el proyecto.

## Código de ejemplo

```java
Label titulo = new Label("Tienda Ing. Diana");
titulo.setFont(Font.font("Arial", FontWeight.BOLD, 24));
titulo.setTextFill(Color.web("#4b1f7e"));

Image img = new Image(getClass().getResource("/img/portatil.png").toExternalForm());
ImageView foto = new ImageView(img);
foto.setFitWidth(160);
foto.setPreserveRatio(true);

Label precio = new Label("$ 2.899.000");
precio.setFont(Font.font(18));
precio.setTextFill(Color.CORAL);

VBox tarjeta = new VBox(8, titulo, foto, precio);
tarjeta.setStyle("-fx-padding: 16; -fx-background-color: #f4effa; -fx-background-radius: 12;");
```

## Taller en clase

1. Crea tu tarjeta de presentación con tu foto, nombre y programa.
2. Galería: muestra 4 productos con imagen, nombre y precio en un `FlowPane`.
3. Al hacer clic en una imagen, muéstrala más grande en otra etiqueta.
4. Define una paleta de 3 colores para tu proyecto y aplícala.

## Reto de la semana

Carrusel: botones “anterior” y “siguiente” que cambian la imagen mostrada.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2014), secciones 14.7 a 14.9.

## Videos y recursos

- [Buscar en YouTube: javafx image imageview tutorial](https://www.youtube.com/results?search_query=javafx+image+imageview+tutorial)
