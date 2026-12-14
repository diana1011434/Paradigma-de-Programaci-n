import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Semana 14 · Clases de JavaFX: Color, Font, Image e ImageView.
 * Un editor de tarjetas de felicitación. Usa Color (rgb, web, gradientes), Font (familia,
 * peso, postura y tamaño), Image creada píxel a píxel con WritableImage o cargada desde un
 * archivo, e ImageView con ajuste de tamaño, rotación y opacidad.
 * Ejecutar (con JavaFX): java --module-path RUTA/javafx-sdk/lib --add-modules javafx.controls EditorTarjetasFX.java
 */
public class EditorTarjetasFX extends Application {
    final Text mensaje = new Text("¡Feliz cumpleaños!");
    final ImageView vista = new ImageView();
    final StackPane tarjeta = new StackPane();
    final ColorPicker colorTexto = new ColorPicker(Color.WHITE);
    final ColorPicker colorFondo1 = new ColorPicker(Color.web("#4B1F7E"));
    final ColorPicker colorFondo2 = new ColorPicker(Color.web("#E07A1F"));
    final ComboBox<String> familia = new ComboBox<>();
    final Slider tamano = new Slider(16, 72, 44);
    final CheckBox negrita = new CheckBox("Negrita"), cursiva = new CheckBox("Cursiva");
    final ComboBox<String> patron = new ComboBox<>();
    final Slider rotacion = new Slider(-45, 45, -8), opacidad = new Slider(0.1, 1, 0.9), escala = new Slider(80, 260, 180);

    @Override
    public void start(Stage escenario) {
        familia.getItems().addAll(Font.getFamilies());
        familia.setValue(Font.getFamilies().contains("Georgia") ? "Georgia" : Font.getDefault().getFamily());
        patron.getItems().addAll("Círculos concéntricos", "Ajedrez", "Arcoíris", "Estrellas");
        patron.setValue("Círculos concéntricos");
        negrita.setSelected(true);
        TextField texto = new TextField(mensaje.getText());
        mensaje.textProperty().bind(texto.textProperty());
        Button abrir = new Button("Usar imagen de mi computador…");
        abrir.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg", "*.gif"));
            var f = fc.showOpenDialog(escenario);
            if (f != null) vista.setImage(new javafx.scene.image.Image(f.toURI().toString()));   // Image desde archivo
        });
        patron.setOnAction(e -> vista.setImage(generar(patron.getValue())));
        for (var c : new Control[]{colorTexto, colorFondo1, colorFondo2, familia, negrita, cursiva}) {
            if (c instanceof ComboBoxBase<?> cb) cb.setOnAction(e -> aplicar());
            if (c instanceof CheckBox cb) cb.setOnAction(e -> aplicar());
        }
        tamano.valueProperty().addListener(o -> aplicar());
        vista.rotateProperty().bind(rotacion.valueProperty());
        vista.opacityProperty().bind(opacidad.valueProperty());
        vista.fitWidthProperty().bind(escala.valueProperty());
        vista.setPreserveRatio(true);

        GridPane panel = new GridPane();
        panel.setHgap(10);
        panel.setVgap(9);
        panel.setPadding(new Insets(14));
        int f = 0;
        panel.addRow(f++, titulo("Texto (Font + Color)"));
        panel.addRow(f++, new Label("Mensaje"), texto);
        panel.addRow(f++, new Label("Familia"), familia);
        panel.addRow(f++, new Label("Tamaño"), tamano);
        panel.addRow(f++, negrita, cursiva);
        panel.addRow(f++, new Label("Color"), colorTexto);
        panel.addRow(f++, titulo("Fondo (LinearGradient)"));
        panel.addRow(f++, new Label("Inicio"), colorFondo1);
        panel.addRow(f++, new Label("Fin"), colorFondo2);
        panel.addRow(f++, titulo("Imagen (Image + ImageView)"));
        panel.addRow(f++, new Label("Generada"), patron);
        panel.add(abrir, 0, f++, 2, 1);
        panel.addRow(f++, new Label("Ancho"), escala);
        panel.addRow(f++, new Label("Rotación"), rotacion);
        panel.addRow(f, new Label("Opacidad"), opacidad);

        VBox contenido = new VBox(18, vista, mensaje);
        contenido.setAlignment(Pos.CENTER);
        tarjeta.getChildren().add(contenido);
        tarjeta.setPrefSize(520, 420);
        tarjeta.setMaxSize(520, 420);
        StackPane centro = new StackPane(tarjeta);
        centro.setStyle("-fx-background-color: #EEEAF3;");

        BorderPane raiz = new BorderPane(centro);
        raiz.setLeft(panel);
        escenario.setTitle("Semana 14 · Editor de tarjetas: Color, Font, Image");
        escenario.setScene(new Scene(raiz, 1000, 560));
        escenario.show();
        vista.setImage(generar(patron.getValue()));
        aplicar();
    }

    Label titulo(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("System", FontWeight.BOLD, 14));
        l.setStyle("-fx-text-fill: #4B1F7E;");
        return l;
    }

    void aplicar() {
        mensaje.setFont(Font.font(familia.getValue(), negrita.isSelected() ? FontWeight.BOLD : FontWeight.NORMAL,
                cursiva.isSelected() ? FontPosture.ITALIC : FontPosture.REGULAR, tamano.getValue()));
        mensaje.setFill(colorTexto.getValue());
        LinearGradient fondo = new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, colorFondo1.getValue()), new Stop(1, colorFondo2.getValue()));
        tarjeta.setBackground(new Background(new BackgroundFill(fondo, new CornerRadii(24), Insets.EMPTY)));
    }

    /** Crea una imagen de 200×200 escribiendo cada píxel con un PixelWriter. */
    static WritableImage generar(String tipo) {
        int n = 200;
        WritableImage img = new WritableImage(n, n);
        PixelWriter pw = img.getPixelWriter();
        for (int y = 0; y < n; y++)
            for (int x = 0; x < n; x++) {
                double dx = x - n / 2.0, dy = y - n / 2.0, d = Math.hypot(dx, dy);
                Color c = switch (tipo) {
                    case "Ajedrez" -> ((x / 25 + y / 25) % 2 == 0) ? Color.WHITE : Color.web("#1D1328");
                    case "Arcoíris" -> Color.hsb(360.0 * x / n, 0.8, 1.0);
                    case "Estrellas" -> (x * 7919 + y * 104729) % 97 == 0 ? Color.WHITE : Color.web("#0B1030").interpolate(Color.web("#3B2A6B"), y / (double) n);
                    default -> Color.hsb((d * 4) % 360, 0.6, 1.0);
                };
                if (!tipo.equals("Ajedrez") && d > n / 2.0) c = Color.TRANSPARENT;   // recorte circular
                pw.setColor(x, y, c);
            }
        return img;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
