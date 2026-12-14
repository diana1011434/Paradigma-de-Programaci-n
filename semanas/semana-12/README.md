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

## ¿Dónde se usa esto?

- **Aplicaciones de escritorio:** Sistemas de punto de venta, inventarios y software de laboratorios usan interfaces gráficas de escritorio como JavaFX.
- **De consola a ventanas:** El usuario final no usa la consola: necesita botones, campos y tablas.

## Material de clase

- [Hoy creamos ventanas: JavaFX en Eclipse](../../material/semana-12/javafx-en-eclipse.pdf) (PDF, 4.0 MB)
- [Guía de instalación de JavaFX en Eclipse](../../material/semana-12/instalacion-javafx-eclipse.pdf) (PDF, 3.9 MB)
- [Video: clase de JavaFX](../../material/semana-12/clase-javafx.mp4) (video, 7.8 MB)
- [Video: crear un proyecto JavaFX en Eclipse](../../material/semana-12/crear-proyecto-javafx.mp4) (video, 1.4 MB)
- [Descargar JavaFX SDK (Gluon)](https://gluonhq.com/products/javafx/) (enlace oficial)
- [Descargar Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/packages/) (enlace oficial)
- [Descargar Scene Builder](https://gluonhq.com/products/scene-builder/) (enlace oficial)

## Programa completo en Java: Conversor de unidades en JavaFX

Tu primera aplicación JavaFX completa: convierte longitud, masa, datos y tiempo. Muestra la estructura de todo programa JavaFX (Application → start(Stage) → Scene → nodo raíz) y usa BorderPane, GridPane, HBox, VBox, ComboBox, TextField, ListView y manejadores de eventos con lambdas.

![Conversor de unidades en JavaFX](../../java/semana-12/ConversorUnidadesFX.png)

Código: [ConversorUnidadesFX.java](../../java/semana-12/ConversorUnidadesFX.java)

Necesita JavaFX: en Eclipse agrega la librería JavaFX y los argumentos de la máquina virtual `--module-path RUTA/javafx-sdk/lib --add-modules javafx.controls`.

### Retos para ampliar

1. Agrega la categoría Temperatura (no es un simple factor: necesita una fórmula).
2. Agrega la categoría Moneda con tasas que el usuario pueda editar.
3. Cambia el estilo con una hoja CSS externa.
4. Guarda el historial en un archivo al cerrar la ventana y cárgalo al abrirla.

## Explicación

### Estructura

Una aplicación hereda de `Application` y sobrescribe `start(Stage stage)`. `launch(args)` la inicia. El **Stage** es la ventana; la **Scene** es su contenido.

### Grafo de escena

El contenido es un árbol de **nodos**: un panel raíz (`VBox`, `BorderPane`…) que contiene controles (`Button`, `Label`, `TextField`) y figuras.

### Controles básicos

`Label` muestra texto; `TextField` recibe texto; `Button` dispara una acción con `setOnAction`.

### Configurar el proyecto

JavaFX no viene dentro del JDK desde la versión 11: se agrega con Maven/Gradle o con el SDK de OpenJFX y los argumentos `--module-path` y `--add-modules javafx.controls`.

## Diagrama: Estructura de una aplicación JavaFX

El grafo de escena (scene graph) es un árbol de nodos.

```mermaid
flowchart TD
  A["Application (tu clase)"] --> S["Stage: la ventana"]
  S --> SC["Scene: el contenido"]
  SC --> R["Nodo raíz: VBox, BorderPane..."]
  R --> L["Label"]
  R --> T["TextField"]
  R --> B["Button"]
```

## Diagrama: Ciclo de vida

```mermaid
flowchart LR
  L["launch(args)"] --> I["init()"] --> S["start(Stage)"] --> U["la ventana espera eventos"] --> X["stop()"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Primera ventana con un botón

Una ventana que saluda al usuario.

```java
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Saludo extends Application {
    @Override
    public void start(Stage stage) {
        TextField nombre = new TextField();
        nombre.setPromptText("Tu nombre");
        Label mensaje = new Label();
        Button boton = new Button("Saludar");
        boton.setOnAction(e -> mensaje.setText("¡Hola, " + nombre.getText() + "!"));
        VBox raiz = new VBox(10, nombre, boton, mensaje);
        raiz.setStyle("-fx-padding: 20");
        stage.setScene(new Scene(raiz, 320, 180));
        stage.setTitle("Mi primera app JavaFX");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
```

Salida / resultado:

```text
Ventana con un campo, un botón y un texto que cambia al hacer clic.
```

**Por qué funciona:** start recibe la ventana (Stage); le ponemos una escena con un VBox que apila los nodos.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Relaciona: Stage, Scene, Node.

<details><summary>Ver solución</summary>

Stage es la ventana; Scene, el contenido; Node, cada elemento (botón, etiqueta, panel).

</details>

2. ¿Qué método debes sobrescribir al heredar de Application?

<details><summary>Ver solución</summary>

start(Stage stage).

</details>

3. Cambia el título y el tamaño de la ventana del ejemplo.

<details><summary>Ver solución</summary>

`stage.setTitle("…"); new Scene(raiz, 500, 300)`

</details>

### Intermedio

4. Ventana con dos TextField (números) y un botón Sumar que muestre el resultado en un Label.

<details><summary>Ver solución</summary>

En el setOnAction convierte con Double.parseDouble y muestra la suma.

</details>

5. Maneja el error si el usuario escribe letras en la calculadora anterior.

<details><summary>Ver solución</summary>

try/catch NumberFormatException y muestra “Escribe números válidos” en el Label.

</details>

6. Agrega un botón Limpiar que borre los campos.

<details><summary>Ver solución</summary>

`campo.clear();`

</details>

### Avanzado

7. Conversor de monedas: ComboBox con USD, EUR y COP, campo de valor y botón Convertir.

<details><summary>Ver solución</summary>

`ComboBox<String> cb = new ComboBox<>(FXCollections.observableArrayList("USD","EUR"));`

</details>

8. Formulario de registro con validación: nombre obligatorio, correo con @ y edad numérica; muestra los errores en rojo.

<details><summary>Ver solución</summary>

`label.setStyle("-fx-text-fill: red");`

</details>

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
- [Buscar en YouTube: javafx desde cero primera ventana](https://www.youtube.com/results?search_query=javafx+desde+cero+primera+ventana)
- [Buscar en YouTube: instalar javafx eclipse](https://www.youtube.com/results?search_query=instalar+javafx+eclipse)
