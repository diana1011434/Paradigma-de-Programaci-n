import java.time.LocalTime;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Semana 15 · Paneles (Panes) y figuras (Shapes).
 * Un reloj analógico construido solo con figuras: Circle para la esfera, Line para las marcas
 * y las manecillas, Polygon para la decoración, Arc para los segundos y Text para los números,
 * todo dentro de un Pane. La ventana organiza el resto con BorderPane, HBox, VBox y TilePane.
 * Una Timeline mueve las manecillas cada segundo.
 * Ejecutar (con JavaFX): java --module-path RUTA/javafx-sdk/lib --add-modules javafx.controls RelojAnalogicoFX.java
 */
public class RelojAnalogicoFX extends Application {
    static final double C = 200, R = 170;                    // centro y radio de la esfera
    final Rotate rotHora = new Rotate(0, C, C), rotMin = new Rotate(0, C, C), rotSeg = new Rotate(0, C, C);
    final Arc arcoSegundos = new Arc(C, C, R + 12, R + 12, 90, 0);
    final Label digital = new Label();
    final String[] ciudades = {"Bogotá", "Madrid", "Tokio", "Nueva York"};
    final int[] diferencia = {0, 6, 14, 0};
    final Label[] relojesMundo = new Label[ciudades.length];

    @Override
    public void start(Stage escenario) {
        Pane esfera = new Pane();                           // Pane: posiciones absolutas
        esfera.setPrefSize(2 * C, 2 * C);
        Circle borde = new Circle(C, C, R + 20, Color.web("#1D1328"));
        Circle fondo = new Circle(C, C, R, Color.web("#F4EFFA"));
        arcoSegundos.setType(ArcType.OPEN);
        arcoSegundos.setFill(null);
        arcoSegundos.setStroke(Color.web("#E0A100"));
        arcoSegundos.setStrokeWidth(5);
        esfera.getChildren().addAll(borde, arcoSegundos, fondo);

        for (int i = 0; i < 60; i++) {                     // marcas de minutos y horas
            double a = Math.toRadians(i * 6);
            boolean hora = i % 5 == 0;
            double r1 = hora ? R - 22 : R - 10;
            Line marca = new Line(C + r1 * Math.sin(a), C - r1 * Math.cos(a), C + (R - 4) * Math.sin(a), C - (R - 4) * Math.cos(a));
            marca.setStrokeWidth(hora ? 4 : 1.5);
            marca.setStroke(hora ? Color.web("#4B1F7E") : Color.GRAY);
            esfera.getChildren().add(marca);
            if (hora) {
                int numero = i == 0 ? 12 : i / 5;
                Text t = new Text(String.valueOf(numero));
                t.setFont(Font.font("System", FontWeight.BOLD, 22));
                t.setFill(Color.web("#4B1F7E"));
                double rt = R - 42;
                t.setX(C + rt * Math.sin(a) - (numero >= 10 ? 13 : 7));
                t.setY(C - rt * Math.cos(a) + 8);
                esfera.getChildren().add(t);
            }
        }
        Polygon estrella = new Polygon();
        for (int i = 0; i < 10; i++) {
            double a = Math.toRadians(i * 36), rr = i % 2 == 0 ? 26 : 11;
            estrella.getPoints().addAll(C + rr * Math.sin(a), C + 60 - rr * Math.cos(a));
        }
        estrella.setFill(Color.web("#E0A100", 0.35));
        esfera.getChildren().add(estrella);

        Line horas = manecilla(R * 0.5, 8, "#1D1328", rotHora);
        Line minutos = manecilla(R * 0.75, 5, "#4B1F7E", rotMin);
        Line segundos = manecilla(R * 0.85, 2, "#C73A1F", rotSeg);
        Circle eje = new Circle(C, C, 8, Color.web("#C73A1F"));
        esfera.getChildren().addAll(horas, minutos, segundos, eje);

        digital.setFont(Font.font("Consolas", FontWeight.BOLD, 34));
        digital.setStyle("-fx-text-fill: #0F7570;");
        CheckBox verSeg = new CheckBox("Mostrar segundero");
        verSeg.setSelected(true);
        segundos.visibleProperty().bind(verSeg.selectedProperty());

        TilePane mundo = new TilePane(10, 10);              // TilePane: celdas del mismo tamaño
        mundo.setPrefColumns(2);
        for (int i = 0; i < ciudades.length; i++) {
            relojesMundo[i] = new Label();
            relojesMundo[i].setPrefSize(150, 60);
            relojesMundo[i].setAlignment(Pos.CENTER);
            relojesMundo[i].setStyle("-fx-background-color: #4B1F7E; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-size: 14;");
            mundo.getChildren().add(relojesMundo[i]);
        }
        Label tituloLado = new Label("Hora digital");
        tituloLado.setFont(Font.font("System", FontWeight.BOLD, 16));
        Label tituloMundo = new Label("Otras ciudades (TilePane)");
        tituloMundo.setFont(Font.font("System", FontWeight.BOLD, 16));
        VBox lado = new VBox(12, tituloLado, digital, verSeg, tituloMundo, mundo);   // VBox: uno debajo del otro
        lado.setPadding(new Insets(24));

        Label pie = new Label("Figuras usadas: Circle · Line · Arc · Polygon · Text   |   Paneles: BorderPane · Pane · VBox · HBox · TilePane");
        HBox barra = new HBox(pie);                          // HBox: uno al lado del otro
        barra.setPadding(new Insets(8, 16, 8, 16));
        barra.setStyle("-fx-background-color: #EEEAF3;");

        BorderPane raiz = new BorderPane();
        raiz.setCenter(esfera);
        raiz.setRight(lado);
        raiz.setBottom(barra);
        BorderPane.setMargin(esfera, new Insets(10));

        Timeline tl = new Timeline(new KeyFrame(Duration.seconds(1), e -> actualizar()));
        tl.setCycleCount(Timeline.INDEFINITE);
        tl.play();
        actualizar();
        escenario.setTitle("Semana 15 · Reloj analógico con Shapes y Panes");
        escenario.setScene(new Scene(raiz, 820, 500));
        escenario.show();
    }

    Line manecilla(double largo, double grosor, String color, Rotate rot) {
        Line l = new Line(C, C + largo * 0.15, C, C - largo);
        l.setStrokeWidth(grosor);
        l.setStroke(Color.web(color));
        l.setStrokeLineCap(StrokeLineCap.ROUND);
        l.getTransforms().add(rot);
        return l;
    }

    void actualizar() {
        LocalTime t = LocalTime.now();
        double s = t.getSecond(), m = t.getMinute() + s / 60, h = t.getHour() % 12 + m / 60;
        rotSeg.setAngle(s * 6);
        rotMin.setAngle(m * 6);
        rotHora.setAngle(h * 30);
        arcoSegundos.setLength(-s * 6);
        digital.setText(String.format("%02d:%02d:%02d", t.getHour(), t.getMinute(), t.getSecond()));
        for (int i = 0; i < ciudades.length; i++) {
            LocalTime o = t.plusHours(diferencia[i]);
            relojesMundo[i].setText(ciudades[i] + "\n" + String.format("%02d:%02d", o.getHour(), o.getMinute()));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
