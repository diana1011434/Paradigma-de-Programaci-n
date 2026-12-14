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

## Explicación

### Propiedades

En JavaFX los atributos de los nodos son **propiedades observables**: `textProperty()`, `widthProperty()`. Puedes reaccionar cuando cambian con `addListener`.

### Binding

`a.bind(b)` hace que `a` siga automáticamente a `b`. Ejemplo: el radio de un círculo enlazado a la mitad del ancho de la ventana.

### Propiedades comunes

Todos los nodos tienen `setStyle` (CSS de JavaFX), `setRotate`, `setOpacity`, `setVisible`, `setDisable`.

### CSS en JavaFX

`btn.setStyle("-fx-background-color: #4b1f7e; -fx-text-fill: white;");` Las propiedades llevan el prefijo `-fx-`. También puedes usar una hoja .css.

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
