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

## ¿Dónde se usa esto?

- **Identidad visual:** Las apps usan los colores y fuentes de la marca; en JavaFX se aplican con Color, Font y hojas de estilo CSS.
- **Catálogos con imágenes:** Una tienda muestra la foto de cada producto con Image e ImageView.

## Programa completo en Java: Editor de tarjetas: Color, Font e Image

Diseña una tarjeta de felicitación: cambia la familia, el tamaño, el peso y la postura de la fuente, los colores del texto y del degradado de fondo, y la imagen, que puede crearse píxel a píxel con WritableImage o cargarse desde tu computador. La ImageView se rota, escala y vuelve transparente.

![Editor de tarjetas: Color, Font e Image](../../java/semana-14/EditorTarjetasFX.png)

Código: [EditorTarjetasFX.java](../../java/semana-14/EditorTarjetasFX.java)

Necesita JavaFX: en Eclipse agrega la librería JavaFX y los argumentos de la máquina virtual `--module-path RUTA/javafx-sdk/lib --add-modules javafx.controls`.

### Retos para ampliar

1. Agrega un efecto DropShadow al texto con color y radio configurables.
2. Agrega otro patrón generado (por ejemplo, ondas con seno y coseno).
3. Guarda la tarjeta como PNG usando snapshot() y ImageIO.
4. Permite poner varias líneas de texto con fuentes distintas.

## Explicación

### Color

`Color.CORAL`, `Color.rgb(75, 31, 126)`, `Color.web("#4b1f7e")`, con transparencia opcional. Se aplica a figuras con `setFill` y `setStroke`.

### Font

`Font.font("Arial", FontWeight.BOLD, 20)`. Se aplica con `setFont` a `Label`, `Text` y controles.

### Image e ImageView

`Image` carga la imagen (archivo, recurso o URL) y `ImageView` la muestra como nodo. `setFitWidth` y `setPreserveRatio(true)` controlan el tamaño.

### Recursos

Pon las imágenes en la carpeta de recursos y cárgalas con `getClass().getResource("/img/logo.png")`: así funcionan también al empaquetar el proyecto.

## Diagrama: Clases de apoyo de JavaFX

```mermaid
classDiagram
  class Color {
    +rgb(r, g, b)$ Color
    +web(String hex)$ Color
  }
  class Font {
    +font(String familia, FontWeight peso, double tamaño)$ Font
  }
  class Image {
    +Image(String url)
  }
  class ImageView {
    +setImage(Image) void
    +setFitWidth(double) void
    +setPreserveRatio(boolean) void
  }
  ImageView --> Image : muestra
```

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

## Ejemplos resueltos

### Ejemplo 1: Tarjeta de producto

Combina Color, Font, Image e ImageView.

```java
Image foto = new Image(getClass().getResourceAsStream("/img/cafe.png"));
ImageView vista = new ImageView(foto);
vista.setFitWidth(160);
vista.setPreserveRatio(true);

Label nombre = new Label("Café de Manizales 500 g");
nombre.setFont(Font.font("Inter", FontWeight.BOLD, 18));
Label precio = new Label("$ 32.000");
precio.setTextFill(Color.web("#c73a1f"));

VBox tarjeta = new VBox(8, vista, nombre, precio);
tarjeta.setStyle("-fx-padding: 16; -fx-background-color: #f4effa; -fx-background-radius: 14;");
```

Salida / resultado:

```text
Una tarjeta con la foto, el nombre en negrita y el precio en coral.
```

**Por qué funciona:** las imágenes del proyecto se cargan como recurso para que funcionen también empaquetadas en el .jar.

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. Crea un Color con RGB (75, 31, 126) y otro con hexadecimal #0f7570.

<details><summary>Ver solución</summary>

`Color.rgb(75, 31, 126); Color.web("#0f7570");`

</details>

2. Pon un Label en Arial cursiva de 20 puntos.

<details><summary>Ver solución</summary>

`Font.font("Arial", FontPosture.ITALIC, 20)`

</details>

### Intermedio

3. Galería: muestra tres imágenes en una fila con el mismo ancho.

<details><summary>Ver solución</summary>

HBox con tres ImageView y setFitWidth igual en cada una.

</details>

4. Botón que cambia el color de fondo de la ventana a uno aleatorio.

<details><summary>Ver solución</summary>

`Color.rgb(r.nextInt(256), r.nextInt(256), r.nextInt(256))` y `pane.setBackground(Background.fill(color))`.

</details>

5. Aplica una hoja de estilos CSS externa a la escena.

<details><summary>Ver solución</summary>

`scene.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm());`

</details>

### Avanzado

6. Visor de imágenes con botones Anterior y Siguiente que recorre un arreglo de rutas.

<details><summary>Ver solución</summary>

Un índice que avanza con módulo y `vista.setImage(new Image(rutas[i]))`.

</details>

7. Paleta de colores: 5 rectángulos y un ColorPicker que cambia el color del rectángulo seleccionado.

<details><summary>Ver solución</summary>

Guarda el rectángulo seleccionado en el evento de clic y aplica `picker.getValue()`.

</details>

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
- [Buscar en YouTube: javafx image imageview](https://www.youtube.com/results?search_query=javafx+image+imageview)
- [Buscar en YouTube: javafx css estilos](https://www.youtube.com/results?search_query=javafx+css+estilos)
