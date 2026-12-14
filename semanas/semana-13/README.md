# Semana 13: Enlace de propiedades y propiedades comunes de los nodos

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Propiedades observables, binding y estilos de los nodos.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-13

## Objetivos

- Usar propiedades de JavaFX y escuchar sus cambios.
- Enlazar propiedades con `bind`.
- Modificar propiedades comunes: estilo, rotación, visibilidad.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización del parcial 2 |
| 35 min | Propiedades, listeners y binding |
| 50 min | Taller: interfaz que se adapta sola |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | setStyle (CSS), setRotate, setVisible, setDisable |
| 60 min | Taller |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Interfaces que reaccionan solas:** Cuando escribes en un buscador y la lista se filtra sola, o un botón se activa solo cuando el formulario está completo, hay enlace de propiedades.
- **Diseño adaptable:** Un círculo que siempre queda en el centro de la ventana aunque cambies su tamaño usa binding.

## Material de clase

- [10 ejercicios de JavaFX para ejecutar en línea](../../material/semana-13/10-ejercicios-javafx.pdf) (PDF, 0.3 MB)

## Programa completo en Java: Mezclador de colores con binding

Mueve los deslizadores de rojo, verde, azul y opacidad: el color del rectángulo, el texto hexadecimal, el color complementario del círculo y su radio están enlazados (bind) a esas propiedades, sin ningún método de actualizar. El campo del rojo usa un enlace bidireccional.

![Mezclador de colores con binding](../../java/semana-13/MezcladorColoresFX.png)

Código: [MezcladorColoresFX.java](../../java/semana-13/MezcladorColoresFX.java)

Necesita JavaFX: en Eclipse agrega la librería JavaFX y los argumentos de la máquina virtual `--module-path RUTA/javafx-sdk/lib --add-modules javafx.controls`.

### Retos para ampliar

1. Agrega deslizadores en modo HSB (tono, saturación, brillo) enlazados al mismo color.
2. Enlaza el tamaño del rectángulo al tamaño de la ventana.
3. Agrega un botón que copie el código hexadecimal al portapapeles.
4. Explica la diferencia entre bind y bindBidirectional con este programa.

## Explicación

### Propiedades

En JavaFX los atributos de los nodos son **propiedades observables**: `textProperty()`, `widthProperty()`. Puedes reaccionar cuando cambian con `addListener`.

### Binding

`a.bind(b)` hace que `a` siga automáticamente a `b`. Ejemplo: el radio de un círculo enlazado a la mitad del ancho de la ventana.

### Propiedades comunes

Todos los nodos tienen `setStyle` (CSS de JavaFX), `setRotate`, `setOpacity`, `setVisible`, `setDisable`.

### CSS en JavaFX

`btn.setStyle("-fx-background-color: #4b1f7e; -fx-text-fill: white;");` Las propiedades llevan el prefijo `-fx-`. También puedes usar una hoja .css.

## Diagrama: Enlace de propiedades

Con bind, el destino sigue al origen automáticamente; con bindBidirectional se siguen mutuamente.

```mermaid
flowchart LR
  T["TextField.textProperty()"] -- "bind" --> L["Label.textProperty()"]
  W["Scene.widthProperty()"] -- "divide(2)" --> C["Circle.centerXProperty()"]
  S["Slider.valueProperty()"] -- "bindBidirectional" --> R["Circle.radiusProperty()"]
```

## Código de ejemplo

```java
Circle circulo = new Circle();
circulo.setFill(Color.web("#4b1f7e"));
Pane pane = new Pane(circulo);

// El círculo siempre queda centrado y crece con la ventana
circulo.centerXProperty().bind(pane.widthProperty().divide(2));
circulo.centerYProperty().bind(pane.heightProperty().divide(2));
circulo.radiusProperty().bind(
        Bindings.min(pane.widthProperty(), pane.heightProperty()).divide(4));

TextField nombre = new TextField();
Button enviar = new Button("Enviar");
// El botón solo se habilita si hay texto
enviar.disableProperty().bind(nombre.textProperty().isEmpty());

nombre.textProperty().addListener((obs, viejo, nuevo) ->
        System.out.println("Cambió de '" + viejo + "' a '" + nuevo + "'"));
```

## Ejemplos resueltos

### Ejemplo 1: Círculo siempre centrado

El centro del círculo se enlaza al ancho y alto del panel.

```java
Pane pane = new Pane();
Circle c = new Circle(50, Color.web("#4b1f7e"));
c.centerXProperty().bind(pane.widthProperty().divide(2));
c.centerYProperty().bind(pane.heightProperty().divide(2));
Slider s = new Slider(10, 150, 50);
c.radiusProperty().bind(s.valueProperty());
pane.getChildren().add(c);
BorderPane root = new BorderPane(pane, null, null, s, null);
```

Salida / resultado:

```text
Al cambiar el tamaño de la ventana el círculo sigue en el centro; el slider cambia el radio.
```

**Por qué funciona:** las propiedades observables avisan sus cambios a quienes están enlazados.

### Ejemplo 2: Botón habilitado solo con datos

El botón Guardar se desactiva mientras el nombre esté vacío.

```java
guardar.disableProperty().bind(nombre.textProperty().isEmpty());
```

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué diferencia hay entre bind y bindBidirectional?

<details><summary>Ver solución</summary>

bind: el destino sigue al origen (y no se puede cambiar a mano). bidirectional: cualquiera de los dos actualiza al otro.

</details>

2. Enlaza el texto de un Label al de un TextField.

<details><summary>Ver solución</summary>

`label.textProperty().bind(campo.textProperty());`

</details>

### Intermedio

3. Muestra en un Label el número de caracteres escritos en un TextArea.

<details><summary>Ver solución</summary>

`label.textProperty().bind(area.textProperty().length().asString("%d caracteres"));`

</details>

4. Un rectángulo que ocupe siempre la mitad del ancho de la ventana.

<details><summary>Ver solución</summary>

`r.widthProperty().bind(pane.widthProperty().divide(2));`

</details>

5. Cambia la opacidad de una imagen con un Slider de 0 a 1.

<details><summary>Ver solución</summary>

`img.opacityProperty().bind(slider.valueProperty());`

</details>

### Avanzado

6. Crea una clase Producto con propiedades JavaFX (StringProperty nombre, DoubleProperty precio) y muestra el total enlazado a cantidad × precio.

<details><summary>Ver solución</summary>

`total.bind(cantidad.multiply(precio));`

</details>

7. Escucha un cambio con addListener: cuando el valor del slider supere 100, cambia el color del círculo a coral.

<details><summary>Ver solución</summary>

`s.valueProperty().addListener((o, viejo, nuevo) -> c.setFill(nuevo.doubleValue() > 100 ? Color.CORAL : Color.PURPLE));`

</details>

## Taller en clase

1. Crea un círculo que siempre quede centrado al cambiar el tamaño de la ventana (binding).
2. Formulario de registro: el botón “Guardar” solo se habilita si todos los campos tienen texto.
3. Un `Slider` que controle la rotación de un rectángulo.
4. Aplica estilos CSS a los botones de tu proyecto con los colores del equipo.

## Reto de la semana

Contador de caracteres en vivo bajo un `TextArea` que se vuelva rojo al pasar de 140.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 2 para quienes tengan permiso.

## Lectura

Liang (2014), secciones 14.5 y 14.6.

## Videos y recursos

- [Buscar en YouTube: javafx binding properties tutorial](https://www.youtube.com/results?search_query=javafx+binding+properties+tutorial)
- [Buscar en YouTube: javafx binding propiedades](https://www.youtube.com/results?search_query=javafx+binding+propiedades)
- [Buscar en YouTube: javafx property listener](https://www.youtube.com/results?search_query=javafx+property+listener)
