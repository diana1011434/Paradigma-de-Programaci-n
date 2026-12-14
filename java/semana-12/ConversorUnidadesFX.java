import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Semana 12 · JavaFX: conceptos y estructura básica de un programa.
 * Un conversor de unidades con la estructura de toda aplicación JavaFX:
 * Application → start(Stage) → Scene → nodo raíz (BorderPane) → controles.
 * Ejecutar (con JavaFX): java --module-path RUTA/javafx-sdk/lib --add-modules javafx.controls ConversorUnidadesFX.java
 */
public class ConversorUnidadesFX extends Application {
    // categoría → {nombre de la unidad, factor respecto a la unidad base}
    static final String[] CATEGORIAS = {"Longitud", "Masa", "Datos", "Tiempo"};
    static final String[][] UNIDADES = {
        {"milímetro", "centímetro", "metro", "kilómetro", "pulgada", "pie", "milla"},
        {"gramo", "kilogramo", "libra", "onza", "tonelada"},
        {"bit", "byte", "kilobyte", "megabyte", "gigabyte", "terabyte"},
        {"segundo", "minuto", "hora", "día", "semana"}};
    static final double[][] FACTORES = {
        {0.001, 0.01, 1, 1000, 0.0254, 0.3048, 1609.344},
        {1, 1000, 453.592, 28.3495, 1_000_000},
        {1, 8, 8 * 1024, 8 * 1024 * 1024.0, 8 * Math.pow(1024, 3), 8 * Math.pow(1024, 4)},
        {1, 60, 3600, 86400, 604800}};

    final ComboBox<String> categoria = new ComboBox<>();
    final ComboBox<String> desde = new ComboBox<>(), hasta = new ComboBox<>();
    final TextField valor = new TextField("5");
    final Label resultado = new Label();
    final Label formula = new Label();
    final ListView<String> historial = new ListView<>();

    @Override
    public void start(Stage escenario) {
        categoria.getItems().addAll(CATEGORIAS);
        categoria.setOnAction(e -> cargarUnidades());          // manejador de eventos con lambda
        desde.setOnAction(e -> convertir());
        hasta.setOnAction(e -> convertir());
        valor.textProperty().addListener((obs, viejo, nuevo) -> convertir());
        Button intercambiar = new Button("⇄ Intercambiar");
        intercambiar.setOnAction(e -> { String d = desde.getValue(); desde.setValue(hasta.getValue()); hasta.setValue(d); });
        Button guardar = new Button("Guardar en el historial");
        guardar.setOnAction(e -> historial.getItems().add(0, resultado.getText()));

        Label titulo = new Label("Conversor de unidades");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 26));
        titulo.setStyle("-fx-text-fill: white;");
        HBox cabecera = new HBox(titulo);
        cabecera.setPadding(new Insets(16));
        cabecera.setStyle("-fx-background-color: #4B1F7E;");

        GridPane formulario = new GridPane();
        formulario.setHgap(12);
        formulario.setVgap(12);
        formulario.setPadding(new Insets(20));
        formulario.addRow(0, new Label("Categoría:"), categoria);
        formulario.addRow(1, new Label("Valor:"), valor);
        formulario.addRow(2, new Label("De:"), desde, intercambiar);
        formulario.addRow(3, new Label("A:"), hasta);
        for (Control c : new Control[]{categoria, valor, desde, hasta}) c.setPrefWidth(220);
        resultado.setFont(Font.font("System", FontWeight.BOLD, 24));
        resultado.setStyle("-fx-text-fill: #0F7570;");
        resultado.setWrapText(true);
        formula.setStyle("-fx-text-fill: #5E5470; -fx-font-family: Consolas;");
        VBox centro = new VBox(10, formulario, resultado, formula, guardar);
        centro.setPadding(new Insets(0, 20, 20, 20));

        VBox lado = new VBox(6, new Label("Historial"), historial);
        lado.setPadding(new Insets(20));
        lado.setPrefWidth(320);
        VBox.setVgrow(historial, Priority.ALWAYS);

        BorderPane raiz = new BorderPane();                  // nodo raíz del grafo de escena
        raiz.setTop(cabecera);
        raiz.setCenter(centro);
        raiz.setRight(lado);
        Label pie = new Label("Stage → Scene → BorderPane (top: HBox · center: VBox con GridPane · right: VBox con ListView)");
        pie.setPadding(new Insets(8, 16, 8, 16));
        pie.setStyle("-fx-text-fill: #5E5470;");
        raiz.setBottom(pie);
        BorderPane.setAlignment(pie, Pos.CENTER_LEFT);

        Scene escena = new Scene(raiz, 860, 460);
        escenario.setTitle("Semana 12 · Conversor de unidades en JavaFX");
        escenario.setScene(escena);
        escenario.show();

        categoria.setValue("Datos");
        cargarUnidades();
        desde.setValue("gigabyte");
        hasta.setValue("megabyte");
        historial.getItems().addAll("1 kilómetro = 0,6214 milla", "3 hora = 10.800 segundo");
    }

    void cargarUnidades() {
        int c = categoria.getSelectionModel().getSelectedIndex();
        if (c < 0) return;
        desde.getItems().setAll(UNIDADES[c]);
        hasta.getItems().setAll(UNIDADES[c]);
        desde.getSelectionModel().select(0);
        hasta.getSelectionModel().select(1);
        convertir();
    }

    void convertir() {
        int c = categoria.getSelectionModel().getSelectedIndex();
        int d = desde.getSelectionModel().getSelectedIndex(), h = hasta.getSelectionModel().getSelectedIndex();
        if (c < 0 || d < 0 || h < 0) return;
        try {
            double v = Double.parseDouble(valor.getText().trim().replace(',', '.'));
            double r = v * FACTORES[c][d] / FACTORES[c][h];
            resultado.setText(String.format("%s %s = %s %s", formato(v), UNIDADES[c][d], formato(r), UNIDADES[c][h]));
            formula.setText(String.format("resultado = valor × %s / %s", formato(FACTORES[c][d]), formato(FACTORES[c][h])));
        } catch (NumberFormatException e) {
            resultado.setText("Escribe un número válido");
            formula.setText("");
        }
    }

    static String formato(double x) {
        if (x != 0 && (Math.abs(x) >= 1e9 || Math.abs(x) < 1e-4)) return String.format("%.4e", x);
        return String.format("%,.4f", x).replaceAll("0+$", "").replaceAll("[.,]$", "");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
