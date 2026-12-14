import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 6 · Sobrescritura de métodos y clases abstractas.
 * Un editor de figuras. Figura es abstracta: no se puede crear con new y obliga a sus hijas
 * a implementar area(), perimetro() y dibujar(). Cada subclase sobrescribe (@Override)
 * esos métodos y toString(). Haz clic en el lienzo para poner la figura elegida.
 * Ejecutar: java EditorFiguras.java
 */
public class EditorFiguras extends JFrame {
    final List<Figura> figuras = new ArrayList<>();
    final JComboBox<String> tipo = new JComboBox<>(new String[]{"Círculo", "Rectángulo", "Triángulo", "Hexágono"});
    final JSlider tamano = new JSlider(20, 120, 60);
    final DefaultListModel<String> descripcion = new DefaultListModel<>();
    final JLabel total = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    final Color[] paleta = {new Color(0x7A4FB0), new Color(0x0F7570), new Color(0xE0A100), new Color(0xC73A1F), new Color(0x3B82F6)};

    EditorFiguras() {
        super("Semana 6 · Editor de figuras con una clase abstracta");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton borrar = new JButton("Borrar todo"), abstracta = new JButton("new Figura()");
        arriba.add(tipo); arriba.add(new JLabel("Tamaño:")); arriba.add(tamano); arriba.add(borrar); arriba.add(abstracta);
        arriba.add(new JLabel("  Haz clic en el lienzo para agregar."));
        borrar.addActionListener(e -> { figuras.clear(); actualizar(); });
        abstracta.addActionListener(e -> JOptionPane.showMessageDialog(this, "Error de compilación: Figura is abstract; cannot be instantiated.\nUna clase abstracta es un molde incompleto: solo se crean objetos de sus subclases."));
        lienzo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mousePressed(java.awt.event.MouseEvent e) { agregar(tipo.getSelectedIndex(), e.getX(), e.getY(), tamano.getValue()); }
        });
        JList<String> l = new JList<>(descripcion);
        l.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(l);
        sp.setPreferredSize(new Dimension(380, 300));
        sp.setBorder(BorderFactory.createTitledBorder("toString() de cada figura"));
        total.setFont(new Font("SansSerif", Font.BOLD, 14));
        total.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(sp, BorderLayout.EAST);
        add(total, BorderLayout.SOUTH);
        setSize(1060, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        agregar(0, 120, 120, 70); agregar(1, 320, 140, 80); agregar(2, 500, 130, 90); agregar(3, 200, 320, 70); agregar(0, 420, 330, 40);
    }

    void agregar(int t, int x, int y, int s) {
        Color c = paleta[figuras.size() % paleta.length];
        figuras.add(switch (t) {
            case 0 -> new Circulo(x, y, c, s);
            case 1 -> new Rectangulo(x, y, c, s * 1.6, s);
            case 2 -> new Triangulo(x, y, c, s * 1.4);
            default -> new Hexagono(x, y, c, s * 0.8);
        });
        actualizar();
    }

    void actualizar() {
        descripcion.clear();
        double area = 0;
        for (Figura f : figuras) { descripcion.addElement(f.toString()); area += f.area(); }   // la misma llamada, distinto método
        total.setText(figuras.size() + " figuras · área total = " + String.format("%,.1f", area) + " px² (cada clase calcula su área a su manera)");
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (Figura f : figuras) f.dibujar(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EditorFiguras().setVisible(true));
    }
}

abstract class Figura {
    protected final int x, y;
    protected final Color color;

    Figura(int x, int y, Color color) { this.x = x; this.y = y; this.color = color; }

    abstract double area();
    abstract double perimetro();
    abstract Shape forma();

    /** Método concreto que usan todas: llama a forma(), que cada hija define. */
    void dibujar(Graphics2D g) {
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 170));
        g.fill(forma());
        g.setColor(color.darker());
        g.setStroke(new BasicStroke(2));
        g.draw(forma());
    }

    @Override public String toString() {
        return String.format("%-10s área %8.1f  perím. %6.1f", getClass().getSimpleName(), area(), perimetro());
    }
}

class Circulo extends Figura {
    private final double r;
    Circulo(int x, int y, Color c, double r) { super(x, y, c); this.r = r; }
    @Override double area() { return Math.PI * r * r; }
    @Override double perimetro() { return 2 * Math.PI * r; }
    @Override Shape forma() { return new java.awt.geom.Ellipse2D.Double(x - r, y - r, 2 * r, 2 * r); }
}

class Rectangulo extends Figura {
    private final double ancho, alto;
    Rectangulo(int x, int y, Color c, double ancho, double alto) { super(x, y, c); this.ancho = ancho; this.alto = alto; }
    @Override double area() { return ancho * alto; }
    @Override double perimetro() { return 2 * (ancho + alto); }
    @Override Shape forma() { return new java.awt.geom.Rectangle2D.Double(x - ancho / 2, y - alto / 2, ancho, alto); }
}

class Triangulo extends Figura {
    private final double lado;
    Triangulo(int x, int y, Color c, double lado) { super(x, y, c); this.lado = lado; }
    @Override double area() { return Math.sqrt(3) / 4 * lado * lado; }
    @Override double perimetro() { return 3 * lado; }
    @Override Shape forma() {
        double h = Math.sqrt(3) / 2 * lado;
        return new Polygon(new int[]{x, (int) (x + lado / 2), (int) (x - lado / 2)}, new int[]{(int) (y - h / 2), (int) (y + h / 2), (int) (y + h / 2)}, 3);
    }
}

class Hexagono extends Figura {
    private final double lado;
    Hexagono(int x, int y, Color c, double lado) { super(x, y, c); this.lado = lado; }
    @Override double area() { return 3 * Math.sqrt(3) / 2 * lado * lado; }
    @Override double perimetro() { return 6 * lado; }
    @Override Shape forma() {
        Polygon p = new Polygon();
        for (int i = 0; i < 6; i++) p.addPoint((int) (x + lado * Math.cos(Math.PI / 3 * i)), (int) (y + lado * Math.sin(Math.PI / 3 * i)));
        return p;
    }

    @Override public String toString() { return super.toString() + "  (6 lados)"; }   // sobrescribe y reutiliza el del padre
}
