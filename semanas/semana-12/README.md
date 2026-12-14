# Semana 12: JavaFX: conceptos y estructura básica de un programa

**Paradigmas de Programación** · Ingeniería de Sistemas · Ing. Diana Carolina Arias Sosa

> Primer programa gráfico: Application, Stage, Scene y el grafo de escena.

**Parcial 2 · Entrega 2 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Paradigma-de-Programaci-n/#semana-12

## Objetivos

- Explicar la estructura de una aplicación JavaFX.
- Crear una ventana con controles básicos.
- Demostrar lo aprendido en el parcial 2 y en la entrega 2 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | De la consola a la ventana: ¿qué cambia? |
| 35 min | Application, start(), Stage, Scene, Parent |
| 55 min | Laboratorio: arma tu escena |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## Explicación

### Estructura

Una aplicación hereda de `Application` y sobrescribe `start(Stage stage)`. `launch(args)` la inicia. El **Stage** es la ventana; la **Scene** es su contenido.

### Grafo de escena

El contenido es un árbol de **nodos**: un panel raíz (`VBox`, `BorderPane`…) que contiene controles (`Button`, `Label`, `TextField`) y figuras.

### Controles básicos

`Label` muestra texto; `TextField` recibe texto; `Button` dispara una acción con `setOnAction`.

### Configurar el proyecto

JavaFX no viene dentro del JDK desde la versión 11: se agrega con Maven/Gradle o con el SDK de OpenJFX y los argumentos `--module-path` y `--add-modules javafx.controls`.

## Código de ejemplo

```java
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Saludo extends Application {
    @Override
    public void start(Stage stage) {
        Label pregunta = new Label("¿Cómo te llamas?");
        TextField nombre = new TextField();
        Button boton = new Button("Saludar");
        Label respuesta = new Label();

        boton.setOnAction(e -> respuesta.setText("¡Hola, " + nombre.getText() + "!"));

        VBox root = new VBox(10, pregunta, nombre, boton, respuesta);
        root.setPadding(new Insets(20));
        stage.setScene(new Scene(root, 320, 200));
        stage.setTitle("Mi primera ventana");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
```

## Taller en clase

1. Ejecuta el programa `Saludo` en tu IDE con JavaFX configurado.
2. Crea una ventana para convertir pesos a dólares con un campo, un botón y una etiqueta de resultado.
3. Dibuja el grafo de escena (árbol de nodos) de tu ventana.
4. Maneja el caso en que el usuario escribe letras: muestra el error en la etiqueta (usa lo visto de excepciones).

## Reto de la semana

Calculadora básica con dos campos y cuatro botones de operación.

## Evidencia de aprendizaje

Parcial del segundo corte. Segunda entrega del proyecto (sustentación en la sesión 2).

## Lectura

Liang (2014), secciones 14.1, 14.3 y 14.4.

## Videos y recursos

- [OpenJFX: primeros pasos](https://openjfx.io/openjfx-docs/)
- [Buscar en YouTube: javafx tutorial español primera ventana](https://www.youtube.com/results?search_query=javafx+tutorial+español+primera+ventana)
