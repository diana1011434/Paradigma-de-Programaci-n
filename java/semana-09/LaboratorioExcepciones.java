import java.awt.*;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import javax.swing.*;

/**
 * Semana 9 · Excepciones: concepto, jerarquía y manejo.
 * Un laboratorio para provocar las excepciones más comunes de Java y atraparlas con try-catch.
 * Para cada una muestra el código que falla, su lugar en la jerarquía (Throwable → Exception →
 * RuntimeException …), si es verificada o no, el mensaje y la traza de la pila.
 * Ejecutar: java LaboratorioExcepciones.java
 */
public class LaboratorioExcepciones extends JFrame {
    final JTextArea codigo = new JTextArea(), traza = new JTextArea();
    final JLabel jerarquia = new JLabel(" ");
    final JTextField dato = new JTextField("doce", 8);

    record Caso(String nombre, String codigo, Runnable accion) {}

    LaboratorioExcepciones() {
        super("Semana 9 · Laboratorio de excepciones");
        List<Caso> casos = List.of(
            new Caso("Convertir texto a número", "int n = Integer.parseInt(dato);", () -> Integer.parseInt(dato.getText())),
            new Caso("Dividir entre cero", "int r = 10 / (dato.length() - dato.length());", () -> { int z = dato.getText().length() - dato.getText().length(); System.out.println(10 / z); }),
            new Caso("Índice fuera del arreglo", "int[] notas = new int[3];\nnotas[dato.length()] = 5;", () -> { int[] a = new int[3]; a[dato.getText().length()] = 5; }),
            new Caso("Objeto nulo", "String s = null;\ns.length();", () -> { String s = dato.getText().isEmpty() ? "" : null; System.out.println(s.length()); }),
            new Caso("Casting inválido", "Object o = dato;\nInteger i = (Integer) o;", () -> { Object o = dato.getText(); System.out.println((Integer) o); }),
            new Caso("Argumento ilegal", "Thread.sleep(-1);  // o new ArrayList<>(-5)", () -> new java.util.ArrayList<>(-5)),
            new Caso("Recursión infinita", "void f() { f(); }", this::infinita),
            new Caso("Sin error", "int n = dato.length() * 2;", () -> System.out.println(dato.getText().length() * 2)));
        JPanel botones = new JPanel(new GridLayout(0, 1, 6, 6));
        botones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fila.add(new JLabel("dato ="));
        fila.add(dato);
        botones.add(fila);
        for (Caso c : casos) {
            JButton b = new JButton(c.nombre());
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.addActionListener(e -> probar(c));
            botones.add(b);
        }
        for (JTextArea t : new JTextArea[]{codigo, traza}) { t.setEditable(false); t.setFont(new Font("Consolas", Font.PLAIN, 13)); t.setMargin(new Insets(10, 10, 10, 10)); }
        codigo.setBackground(new Color(0x1D1328)); codigo.setForeground(new Color(0xF2ECFA));
        traza.setForeground(new Color(0xB3261E));
        jerarquia.setFont(new Font("SansSerif", Font.BOLD, 15));
        jerarquia.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        JPanel derecha = new JPanel(new BorderLayout());
        JScrollPane sc = new JScrollPane(codigo);
        sc.setPreferredSize(new Dimension(600, 250));
        derecha.add(sc, BorderLayout.NORTH);
        derecha.add(jerarquia, BorderLayout.CENTER);
        JScrollPane st = new JScrollPane(traza);
        st.setPreferredSize(new Dimension(600, 230));
        derecha.add(st, BorderLayout.SOUTH);
        add(botones, BorderLayout.WEST);
        add(derecha, BorderLayout.CENTER);
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        probar(casos.get(0));
    }

    void infinita() { infinita(); }

    void probar(Caso c) {
        StringBuilder s = new StringBuilder("try {\n");
        c.codigo().lines().forEach(l -> s.append("    ").append(l).append('\n'));
        try {
            c.accion().run();
            s.append("} catch (Exception e) { ... }\n\n// ✓ No ocurrió ninguna excepción: el catch no se ejecuta.");
            jerarquia.setText("Sin excepción");
            jerarquia.setForeground(new Color(0x0F7570));
            traza.setText("");
        } catch (Throwable t) {                         // se atrapa también StackOverflowError (un Error, no una Exception)
            s.append("} catch (").append(t.getClass().getSimpleName()).append(" e) {\n    // ← el control salta aquí\n    System.out.println(e.getMessage());\n}");
            String tipo = t instanceof RuntimeException ? "NO verificada (RuntimeException): el compilador no obliga a atraparla"
                        : t instanceof Error ? "Error: problema grave de la JVM, normalmente no se atrapa"
                        : "VERIFICADA: el compilador obliga a atraparla o declararla con throws";
            jerarquia.setText("<html>" + jerarquiaDe(t) + "<br><span style='font-weight:normal'>" + tipo + "<br>getMessage(): " + t.getMessage() + "</span></html>");
            jerarquia.setForeground(new Color(0x4B1F7E));
            StringWriter w = new StringWriter();
            t.printStackTrace(new PrintWriter(w));
            String[] lineas = w.toString().split("\n");
            traza.setText(String.join("\n", java.util.Arrays.copyOf(lineas, Math.min(12, lineas.length))));
        }
        codigo.setText(s.toString());
    }

    static String jerarquiaDe(Throwable t) {
        java.util.Deque<String> pila = new java.util.ArrayDeque<>();
        for (Class<?> k = t.getClass(); k != Object.class; k = k.getSuperclass()) pila.push(k.getSimpleName());
        return String.join(" → ", pila);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LaboratorioExcepciones().setVisible(true));
    }
}
