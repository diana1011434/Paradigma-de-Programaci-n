import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;

/**
 * Semana 1 · Introducción a los paradigmas de programación.
 * Resuelve el mismo problema —sumar los cuadrados de los números pares de una lista— con
 * cuatro paradigmas: imperativo, orientado a objetos, funcional y recursivo/declarativo.
 * Muestra el código de cada uno, su resultado y cuántas líneas necesita.
 * Ejecutar: java ComparadorParadigmas.java
 */
public class ComparadorParadigmas extends JFrame {
    final JTextField entrada = new JTextField("3, 8, 5, 12, 7, 2, 10, 1", 30);
    final JPanel tarjetas = new JPanel(new GridLayout(2, 2, 12, 12));

    // ---------- 1. Imperativo: cómo hacerlo, paso a paso, cambiando variables ----------
    static int imperativo(int[] datos) {
        int suma = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] % 2 == 0) {
                suma = suma + datos[i] * datos[i];
            }
        }
        return suma;
    }

    // ---------- 2. Orientado a objetos: objetos con estado y comportamiento ----------
    static class Numero {
        private final int valor;
        Numero(int v) { valor = v; }
        boolean esPar() { return valor % 2 == 0; }
        int cuadrado() { return valor * valor; }
    }

    static class ListaNumeros {
        private final List<Numero> numeros = new ArrayList<>();
        void agregar(Numero n) { numeros.add(n); }
        int sumaCuadradosPares() {
            int s = 0;
            for (Numero n : numeros) if (n.esPar()) s += n.cuadrado();
            return s;
        }
    }

    static int orientadoObjetos(int[] datos) {
        ListaNumeros lista = new ListaNumeros();
        for (int d : datos) lista.agregar(new Numero(d));
        return lista.sumaCuadradosPares();
    }

    // ---------- 3. Funcional: qué se quiere, con funciones y sin cambiar variables ----------
    static int funcional(int[] datos) {
        return Arrays.stream(datos)
                     .filter(n -> n % 2 == 0)
                     .map(n -> n * n)
                     .sum();
    }

    // ---------- 4. Recursivo (estilo declarativo/lógico): define la respuesta por casos ----------
    static int recursivo(int[] datos, int i) {
        if (i == datos.length) return 0;                                   // caso base
        int aporte = datos[i] % 2 == 0 ? datos[i] * datos[i] : 0;
        return aporte + recursivo(datos, i + 1);
    }

    ComparadorParadigmas() {
        super("Semana 1 · Un problema, cuatro paradigmas");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton ok = new JButton("Resolver con los 4 paradigmas");
        arriba.add(new JLabel("Números separados por coma:"));
        arriba.add(entrada);
        arriba.add(ok);
        ok.addActionListener(e -> resolver());
        entrada.addActionListener(e -> resolver());
        tarjetas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(arriba, BorderLayout.NORTH);
        add(tarjetas, BorderLayout.CENTER);
        setSize(1100, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        resolver();
    }

    void resolver() {
        int[] datos;
        try {
            datos = Arrays.stream(entrada.getText().split(",")).map(String::trim).filter(s -> !s.isEmpty()).mapToInt(Integer::parseInt).toArray();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Escribe solo números enteros separados por coma.");
            return;
        }
        tarjetas.removeAll();
        tarjeta("Imperativo", new Color(0xC73A1F), imperativo(datos), """
            int suma = 0;
            for (int i = 0; i < datos.length; i++) {
                if (datos[i] % 2 == 0) {
                    suma = suma + datos[i] * datos[i];
                }
            }
            return suma;""", "Le dices al computador CÓMO hacerlo, paso a paso. La variable suma cambia en cada vuelta.");
        tarjeta("Orientado a objetos", new Color(0x4B1F7E), orientadoObjetos(datos), """
            class Numero {
                boolean esPar() { ... }
                int cuadrado() { ... }
            }
            class ListaNumeros {
                int sumaCuadradosPares() { ... }
            }
            return lista.sumaCuadradosPares();""", "Modelas el problema con objetos que tienen datos y comportamiento, y les pides que colaboren.");
        tarjeta("Funcional", new Color(0x0F7570), funcional(datos), """
            return Arrays.stream(datos)
                         .filter(n -> n % 2 == 0)
                         .map(n -> n * n)
                         .sum();""", "Describes QUÉ quieres combinando funciones. No hay variables que cambien.");
        tarjeta("Recursivo / declarativo", new Color(0xE07A1F), recursivo(datos, 0), """
            int f(datos, i) {
                if (i == datos.length) return 0;
                int aporte = par ? datos[i]² : 0;
                return aporte + f(datos, i + 1);
            }""", "Defines la respuesta por casos, como una regla lógica: el caso base y cómo se construye el resto.");
        tarjetas.revalidate();
        tarjetas.repaint();
    }

    void tarjeta(String nombre, Color color, int resultado, String codigo, String idea) {
        JPanel p = new JPanel(new BorderLayout(4, 4));
        p.setBorder(BorderFactory.createLineBorder(color, 3, true));
        JLabel t = new JLabel("  " + nombre + "   →   resultado = " + resultado);
        t.setOpaque(true);
        t.setBackground(color);
        t.setForeground(Color.WHITE);
        t.setFont(new Font("SansSerif", Font.BOLD, 16));
        t.setPreferredSize(new Dimension(100, 34));
        JTextArea c = new JTextArea(codigo);
        c.setEditable(false);
        c.setFont(new Font("Consolas", Font.PLAIN, 14));
        c.setMargin(new Insets(8, 10, 8, 10));
        c.setBackground(new Color(0xFAF8FD));
        JLabel i = new JLabel("<html><div style='padding:6px'>" + idea + "  <i>(" + codigo.lines().count() + " líneas)</i></div></html>");
        i.setFont(new Font("SansSerif", Font.PLAIN, 13));
        p.add(t, BorderLayout.NORTH);
        p.add(c, BorderLayout.CENTER);
        p.add(i, BorderLayout.SOUTH);
        tarjetas.add(p);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ComparadorParadigmas().setVisible(true));
    }
}
