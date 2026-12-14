import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Semana 10 · throw, throws, finally y excepciones propias.
 * Una tienda en línea con dos excepciones propias: StockInsuficienteException (verificada,
 * extends Exception) y CuponInvalidoException (no verificada, extends RuntimeException).
 * Los métodos las lanzan con throw y las declaran con throws; el bloque finally registra
 * cada intento de compra, salga bien o mal.
 * Ejecutar: java TiendaExcepciones.java
 */
public class TiendaExcepciones extends JFrame {
    final Inventario inventario = new Inventario();
    final JComboBox<String> producto = new JComboBox<>();
    final JSpinner cantidad = new JSpinner(new SpinnerNumberModel(1, -5, 50, 1));
    final JTextField cupon = new JTextField("POLI10", 8);
    final DefaultTableModel stock = new DefaultTableModel(new String[]{"Producto", "Precio", "Unidades"}, 0);
    final DefaultListModel<String> log = new DefaultListModel<>();
    final JLabel mensaje = new JLabel(" ");
    int intentos;

    TiendaExcepciones() {
        super("Semana 10 · Tienda con excepciones propias");
        for (String p : inventario.productos()) producto.addItem(p);
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton comprar = new JButton("Comprar");
        arriba.add(producto); arriba.add(new JLabel("Cantidad:")); arriba.add(cantidad);
        arriba.add(new JLabel("Cupón:")); arriba.add(cupon); arriba.add(comprar);
        comprar.addActionListener(e -> comprar());
        JTable t = new JTable(stock);
        t.setRowHeight(24);
        JList<String> l = new JList<>(log);
        l.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane sl = new JScrollPane(l);
        sl.setBorder(BorderFactory.createTitledBorder("Registro escrito en el bloque finally"));
        sl.setPreferredSize(new Dimension(480, 300));
        mensaje.setFont(new Font("SansSerif", Font.BOLD, 14));
        mensaje.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(t), BorderLayout.CENTER);
        add(sl, BorderLayout.EAST);
        add(mensaje, BorderLayout.SOUTH);
        setSize(1000, 460);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        refrescar();
        // intentos de ejemplo
        producto.setSelectedIndex(0); cantidad.setValue(2); comprar();
        producto.setSelectedIndex(2); cantidad.setValue(9); comprar();
        cupon.setText("GRATIS"); producto.setSelectedIndex(1); cantidad.setValue(1); comprar();
        cupon.setText("POLI10");
    }

    void comprar() {
        String p = (String) producto.getSelectedItem();
        int c = (Integer) cantidad.getValue();
        String resultado = "?";
        intentos++;
        try {
            double total = inventario.vender(p, c, cupon.getText().trim());   // puede lanzar varias excepciones
            resultado = "OK $" + String.format("%,.0f", total);
            mostrar(new Color(0x0F7570), "✓ Compraste " + c + " × " + p + ". Total: $" + String.format("%,.0f", total));
        } catch (StockInsuficienteException ex) {           // verificada: el compilador obliga a atraparla
            resultado = "StockInsuficienteException";
            mostrar(new Color(0xC73A1F), "✗ " + ex.getMessage() + " Faltan " + ex.getFaltantes() + " unidades.");
        } catch (CuponInvalidoException ex) {                // propia, no verificada
            resultado = "CuponInvalidoException";
            mostrar(new Color(0xE07A1F), "✗ " + ex.getMessage());
        } catch (IllegalArgumentException ex) {              // de Java, lanzada con throw
            resultado = "IllegalArgumentException";
            mostrar(new Color(0xC73A1F), "✗ " + ex.getMessage());
        } finally {
            // se ejecuta SIEMPRE: haya o no excepción
            log.addElement(String.format("#%02d  %-10s ×%-3d cupón=%-7s → %s", intentos, p, c, cupon.getText(), resultado));
            refrescar();
        }
    }

    void mostrar(Color c, String m) { mensaje.setForeground(c); mensaje.setText(m); }

    void refrescar() {
        stock.setRowCount(0);
        for (String p : inventario.productos()) stock.addRow(new Object[]{p, String.format("$ %,.0f", inventario.precio(p)), inventario.unidades(p)});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TiendaExcepciones().setVisible(true));
    }
}

/** Excepción propia VERIFICADA: hereda de Exception. */
class StockInsuficienteException extends Exception {
    private final int faltantes;
    StockInsuficienteException(String producto, int faltantes) {
        super("No hay suficientes unidades de " + producto + ".");
        this.faltantes = faltantes;
    }
    int getFaltantes() { return faltantes; }
}

/** Excepción propia NO verificada: hereda de RuntimeException. */
class CuponInvalidoException extends RuntimeException {
    CuponInvalidoException(String cupon) { super("El cupón \"" + cupon + "\" no existe o está vencido."); }
}

class Inventario {
    private final Map<String, double[]> datos = new LinkedHashMap<>();   // {precio, unidades}
    private static final Map<String, Double> CUPONES = Map.of("", 0.0, "POLI10", 0.10, "JAVA20", 0.20);

    Inventario() {
        datos.put("Teclado", new double[]{85_000, 6});
        datos.put("Mouse", new double[]{45_000, 10});
        datos.put("Audífonos", new double[]{120_000, 4});
        datos.put("Monitor", new double[]{690_000, 2});
        datos.put("USB 64 GB", new double[]{32_000, 15});
    }

    java.util.Set<String> productos() { return datos.keySet(); }
    double precio(String p) { return datos.get(p)[0]; }
    int unidades(String p) { return (int) datos.get(p)[1]; }

    /** throws declara la excepción verificada para que quien llame la maneje. */
    double vender(String p, int cantidad, String cupon) throws StockInsuficienteException {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        Double descuento = CUPONES.get(cupon.toUpperCase());
        if (descuento == null) throw new CuponInvalidoException(cupon);
        double[] d = datos.get(p);
        if (cantidad > d[1]) throw new StockInsuficienteException(p, cantidad - (int) d[1]);
        d[1] -= cantidad;
        return d[0] * cantidad * (1 - descuento);
    }
}
