import java.time.LocalDate;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Semana 16 · Programación funcional y por eventos.
 * Un gestor de tareas. Los eventos (clic, Enter, doble clic, teclas Ctrl+N / Supr) se manejan con
 * lambdas; los filtros son Predicate que se combinan con and(); el orden usa Comparator; y las
 * estadísticas se calculan con streams (filter, map, collect, groupingBy, average).
 * Ejecutar (con JavaFX): java --module-path RUTA/javafx-sdk/lib --add-modules javafx.controls GestorTareasFX.java
 */
public class GestorTareasFX extends Application {

    record Tarea(String titulo, String materia, int prioridad, LocalDate fecha, boolean hecha) {
        Tarea alternar() { return new Tarea(titulo, materia, prioridad, fecha, !hecha); }   // inmutable: se crea otra
        @Override public String toString() {
            return (hecha ? "✔ " : "○ ") + titulo + "  [" + materia + " · P" + prioridad + " · " + fecha + "]";
        }
    }

    final ObservableList<Tarea> tareas = FXCollections.observableArrayList();
    final FilteredList<Tarea> filtradas = new FilteredList<>(tareas);
    final ComboBox<String> filtroMateria = new ComboBox<>(), orden = new ComboBox<>();
    final CheckBox soloPendientes = new CheckBox("Solo pendientes");
    final TextField buscar = new TextField();
    final Label estadisticas = new Label();
    final PieChart grafica = new PieChart();
    final ListView<Tarea> lista = new ListView<>();

    @Override
    public void start(Stage escenario) {
        LocalDate hoy = LocalDate.now();
        tareas.addAll(
            new Tarea("Taller de herencia", "Paradigmas", 3, hoy.plusDays(2), false),
            new Tarea("Leer sobre lambdas", "Paradigmas", 2, hoy.plusDays(1), true),
            new Tarea("Ejercicios de pilas", "Estructuras", 3, hoy.plusDays(3), false),
            new Tarea("Repasar consultas JOIN", "Bases de datos", 1, hoy.plusDays(6), false),
            new Tarea("Interfaz en JavaFX", "Paradigmas", 3, hoy.plusDays(5), false),
            new Tarea("Quiz de recursión", "Programación", 2, hoy, true),
            new Tarea("Informe del proyecto", "Estructuras", 2, hoy.plusDays(8), false));

        TextField titulo = new TextField();
        titulo.setPromptText("Nueva tarea y Enter");
        ComboBox<String> materia = new ComboBox<>(FXCollections.observableArrayList("Paradigmas", "Estructuras", "Programación", "Bases de datos"));
        materia.setValue("Paradigmas");
        Spinner<Integer> prioridad = new Spinner<>(1, 3, 2);
        prioridad.setPrefWidth(70);
        DatePicker fecha = new DatePicker(hoy.plusDays(7));
        Button agregar = new Button("Agregar");
        Runnable accionAgregar = () -> {                      // una lambda guardada en una variable
            if (titulo.getText().isBlank()) return;
            tareas.add(new Tarea(titulo.getText().trim(), materia.getValue(), prioridad.getValue(), fecha.getValue(), false));
            titulo.clear();
        };
        agregar.setOnAction(e -> accionAgregar.run());
        titulo.setOnAction(e -> accionAgregar.run());

        filtroMateria.getItems().addAll("Todas", "Paradigmas", "Estructuras", "Programación", "Bases de datos");
        filtroMateria.setValue("Todas");
        orden.getItems().addAll("Fecha", "Prioridad", "Título");
        orden.setValue("Fecha");
        buscar.setPromptText("Buscar…");
        filtroMateria.setOnAction(e -> aplicarFiltro());
        soloPendientes.setOnAction(e -> aplicarFiltro());
        buscar.textProperty().addListener((o, a, b) -> aplicarFiltro());

        SortedList<Tarea> ordenadas = new SortedList<>(filtradas);
        ordenadas.comparatorProperty().bind(javafx.beans.binding.Bindings.createObjectBinding(() -> switch (orden.getValue()) {
            case "Prioridad" -> Comparator.comparingInt(Tarea::prioridad).reversed().thenComparing(Tarea::fecha);
            case "Título" -> Comparator.comparing(Tarea::titulo, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparing(Tarea::fecha);
        }, orden.valueProperty()));
        lista.setItems(ordenadas);
        lista.setOnMouseClicked(e -> { if (e.getClickCount() == 2) alternar(lista.getSelectionModel().getSelectedItem()); });

        Button marcar = new Button("Marcar hecha / pendiente");
        marcar.setOnAction(e -> alternar(lista.getSelectionModel().getSelectedItem()));
        Button borrarHechas = new Button("Borrar las hechas");
        borrarHechas.setOnAction(e -> tareas.removeIf(Tarea::hecha));     // referencia a método

        tareas.addListener((javafx.collections.ListChangeListener<Tarea>) c -> actualizarEstadisticas());

        HBox nueva = new HBox(8, titulo, materia, new Label("Prioridad"), prioridad, fecha, agregar);
        HBox filtros = new HBox(8, new Label("Materia:"), filtroMateria, soloPendientes, buscar, new Label("Ordenar por:"), orden);
        HBox acciones = new HBox(8, marcar, borrarHechas, new Label("Atajos: Ctrl+N nueva · Supr borra · doble clic marca"));
        for (HBox h : new HBox[]{nueva, filtros, acciones}) h.setPadding(new Insets(6, 12, 6, 12));
        VBox arriba = new VBox(nueva, filtros);
        estadisticas.setFont(Font.font("Consolas", 13));
        estadisticas.setWrapText(true);
        grafica.setTitle("Pendientes por materia");
        grafica.setLegendVisible(false);
        grafica.setPrefSize(330, 260);
        Label tituloStats = new Label("Estadísticas con streams");
        tituloStats.setFont(Font.font("System", FontWeight.BOLD, 15));
        VBox lado = new VBox(8, tituloStats, estadisticas, grafica);
        lado.setPadding(new Insets(10));
        lado.setPrefWidth(350);

        BorderPane raiz = new BorderPane(lista);
        raiz.setTop(arriba);
        raiz.setRight(lado);
        raiz.setBottom(acciones);
        BorderPane.setMargin(lista, new Insets(0, 0, 0, 12));
        Scene escena = new Scene(raiz, 1100, 560);
        // eventos de teclado globales
        escena.getAccelerators().put(new KeyCodeCombination(KeyCode.N, KeyCombination.SHORTCUT_DOWN), titulo::requestFocus);
        lista.setOnKeyPressed(e -> { if (e.getCode() == KeyCode.DELETE) tareas.remove(lista.getSelectionModel().getSelectedItem()); });
        escenario.setTitle("Semana 16 · Gestor de tareas funcional y por eventos");
        escenario.setScene(escena);
        escenario.show();
        aplicarFiltro();
        actualizarEstadisticas();
    }

    void alternar(Tarea t) {
        if (t == null) return;
        tareas.set(tareas.indexOf(t), t.alternar());
    }

    void aplicarFiltro() {
        Predicate<Tarea> porMateria = t -> filtroMateria.getValue().equals("Todas") || t.materia().equals(filtroMateria.getValue());
        Predicate<Tarea> pendiente = t -> !soloPendientes.isSelected() || !t.hecha();
        Predicate<Tarea> texto = t -> t.titulo().toLowerCase().contains(buscar.getText().toLowerCase());
        filtradas.setPredicate(porMateria.and(pendiente).and(texto));      // composición de funciones
    }

    void actualizarEstadisticas() {
        long hechas = tareas.stream().filter(Tarea::hecha).count();
        double promedio = tareas.stream().filter(t -> !t.hecha()).mapToInt(Tarea::prioridad).average().orElse(0);
        String proxima = tareas.stream().filter(t -> !t.hecha()).min(Comparator.comparing(Tarea::fecha)).map(Tarea::titulo).orElse("ninguna");
        Map<String, Long> porMateria = tareas.stream().filter(t -> !t.hecha())
                .collect(Collectors.groupingBy(Tarea::materia, java.util.TreeMap::new, Collectors.counting()));
        String urgentes = tareas.stream().filter(t -> !t.hecha() && t.prioridad() == 3).map(Tarea::titulo).collect(Collectors.joining(", "));
        estadisticas.setText(String.format("Total: %d · hechas: %d (%.0f %%)%nPrioridad promedio pendiente: %.1f%nPróxima a vencer: %s%nUrgentes (P3): %s",
                tareas.size(), hechas, tareas.isEmpty() ? 0.0 : 100.0 * hechas / tareas.size(), promedio, proxima, urgentes.isEmpty() ? "ninguna" : urgentes));
        grafica.getData().setAll(porMateria.entrySet().stream().map(e -> new PieChart.Data(e.getKey() + " (" + e.getValue() + ")", e.getValue())).toList());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
