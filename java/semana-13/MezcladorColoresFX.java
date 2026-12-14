import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Semana 13 · Enlace de propiedades (binding) y propiedades comunes de los nodos.
 * Un mezclador de colores: los deslizadores de rojo, verde, azul y opacidad están ENLAZADOS
 * (bind) al color del rectángulo, al texto hexadecimal y al radio del círculo. No hay
 * ningún "actualizar()": cuando cambia una propiedad, las que dependen de ella cambian solas.
 * Además el círculo está enlazado al tamaño de la ventana y a la rotación.
 * Ejecutar (con JavaFX): java --module-path RUTA/javafx-sdk/lib --add-modules javafx.controls MezcladorColoresFX.java
 */
public class MezcladorColoresFX extends Application {

    @Override
    public void start(Stage escenario) {
        Slider rojo = deslizador(0, 255, 75), verde = deslizador(0, 255, 31), azul = deslizador(0, 255, 126);
        Slider opacidad = deslizador(0, 1, 0.9), rotacion = deslizador(0, 360, 20), tamano = deslizador(20, 140, 80);

        // Un binding calculado a partir de cuatro propiedades
        ObjectBinding<Color> color = Bindings.createObjectBinding(
                () -> Color.rgb((int) rojo.getValue(), (int) verde.getValue(), (int) azul.getValue(), opacidad.getValue()),
                rojo.valueProperty(), verde.valueProperty(), azul.valueProperty(), opacidad.valueProperty());

        Rectangle muestra = new Rectangle(260, 160);
        muestra.setArcWidth(30);
        muestra.setArcHeight(30);
        muestra.fillProperty().bind(color);                                   // bind unidireccional
        muestra.rotateProperty().bind(rotacion.valueProperty());

        Circle circulo = new Circle();
        circulo.radiusProperty().bind(tamano.valueProperty());
        circulo.fillProperty().bind(Bindings.createObjectBinding(() -> color.get().invert(), color));   // color complementario
        circulo.setStroke(Color.WHITE);
        circulo.setStrokeWidth(4);

        Label hex = new Label();
        hex.textProperty().bind(Bindings.createStringBinding(
                () -> String.format("#%02X%02X%02X  ·  rgba(%d, %d, %d, %.2f)", (int) rojo.getValue(), (int) verde.getValue(), (int) azul.getValue(),
                        (int) rojo.getValue(), (int) verde.getValue(), (int) azul.getValue(), opacidad.getValue()),
                rojo.valueProperty(), verde.valueProperty(), azul.valueProperty(), opacidad.valueProperty()));
        hex.setFont(Font.font("Consolas", FontWeight.BOLD, 18));

        // Bind bidireccional: el campo de texto y el deslizador se sincronizan en ambos sentidos
        TextField campoRojo = new TextField();
        campoRojo.setPrefWidth(60);
        campoRojo.textProperty().bindBidirectional(rojo.valueProperty(), new javafx.util.converter.NumberStringConverter("#"));

        Label tamanoTexto = new Label();
        tamanoTexto.textProperty().bind(Bindings.format("radio = %.0f px · área = %.0f px²", tamano.valueProperty(),
                Bindings.createDoubleBinding(() -> Math.PI * tamano.getValue() * tamano.getValue(), tamano.valueProperty())));

        GridPane controles = new GridPane();
        controles.setHgap(10);
        controles.setVgap(10);
        controles.setPadding(new Insets(16));
        controles.addRow(0, new Label("Rojo"), rojo, campoRojo);
        controles.addRow(1, new Label("Verde"), verde, valor(verde));
        controles.addRow(2, new Label("Azul"), azul, valor(azul));
        controles.addRow(3, new Label("Opacidad"), opacidad, valor(opacidad));
        controles.addRow(4, new Label("Rotación"), rotacion, valor(rotacion));
        controles.addRow(5, new Label("Radio círculo"), tamano, valor(tamano));
        controles.add(hex, 0, 6, 3, 1);
        controles.add(tamanoTexto, 0, 7, 3, 1);

        StackPane escenarioColor = new StackPane(muestra, circulo);
        escenarioColor.setStyle("-fx-background-color: linear-gradient(to bottom right, #f4effa, #d9c8f0);");
        escenarioColor.setPrefWidth(420);

        Label explicacion = new Label("muestra.fillProperty().bind(color) · circulo.radiusProperty().bind(tamano.valueProperty()) · campoRojo ⇄ rojo (bindBidirectional)");
        explicacion.setPadding(new Insets(8, 16, 8, 16));
        explicacion.setStyle("-fx-text-fill: #5E5470;");

        BorderPane raiz = new BorderPane(escenarioColor);
        raiz.setLeft(controles);
        raiz.setBottom(explicacion);
        escenario.setTitle("Semana 13 · Mezclador de colores con binding");
        escenario.setScene(new Scene(raiz, 980, 480));
        escenario.show();
    }

    Slider deslizador(double min, double max, double v) {
        Slider s = new Slider(min, max, v);
        s.setPrefWidth(250);
        return s;
    }

    Label valor(Slider s) {
        Label l = new Label();
        l.textProperty().bind(s.valueProperty().asString("%.2f"));
        return l;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
