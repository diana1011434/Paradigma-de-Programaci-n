import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 2 · Conceptos básicos de POO: clases, objetos, atributos y métodos.
 * Una clase Mascota con atributos (nombre, energía, hambre, felicidad) y métodos
 * (alimentar, jugar, dormir, pasarTiempo). Puedes crear varios objetos de la misma
 * clase y cada uno guarda su propio estado.
 * Ejecutar: java MascotaVirtual.java
 */
public class MascotaVirtual extends JFrame {
    final List<Mascota> mascotas = new ArrayList<>();
    Mascota seleccionada;
    final DefaultListModel<Mascota> modelo = new DefaultListModel<>();
    final JList<Mascota> lista = new JList<>(modelo);
    final Lienzo lienzo = new Lienzo();
    final Timer reloj = new Timer(1000, e -> { for (Mascota m : mascotas) m.pasarTiempo(); lienzo.repaint(); lista.repaint(); });

    MascotaVirtual() {
        super("Semana 2 · Mascotas virtuales: una clase, muchos objetos");
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton crear = new JButton("new Mascota(...)"), comer = new JButton("alimentar()"), jugar = new JButton("jugar()"), dormir = new JButton("dormir()");
        for (JButton b : new JButton[]{crear, comer, jugar, dormir}) { b.setFont(new Font("Consolas", Font.BOLD, 14)); acciones.add(b); }
        crear.addActionListener(e -> {
            String n = JOptionPane.showInputDialog(this, "Nombre de la nueva mascota:");
            if (n != null && !n.isBlank()) crear(n.trim(), new Color((int) (Math.random() * 0xFFFFFF)));
        });
        comer.addActionListener(e -> { if (seleccionada != null) seleccionada.alimentar(); lienzo.repaint(); });
        jugar.addActionListener(e -> { if (seleccionada != null) seleccionada.jugar(); lienzo.repaint(); });
        dormir.addActionListener(e -> { if (seleccionada != null) seleccionada.dormir(); lienzo.repaint(); });
        lista.addListSelectionListener(e -> { seleccionada = lista.getSelectedValue(); lienzo.repaint(); });
        lista.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JScrollPane sp = new JScrollPane(lista);
        sp.setPreferredSize(new Dimension(250, 300));
        sp.setBorder(BorderFactory.createTitledBorder("Objetos creados"));
        add(acciones, BorderLayout.NORTH);
        add(sp, BorderLayout.WEST);
        add(lienzo, BorderLayout.CENTER);
        setSize(960, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        crear("Pixel", new Color(0x7A4FB0));
        crear("Byte", new Color(0x0F7570));
        crear("Bug", new Color(0xE07A1F));
        mascotas.get(1).jugar(); mascotas.get(1).jugar();
        mascotas.get(2).dormir();
        lista.setSelectedIndex(0);
        reloj.start();
    }

    void crear(String nombre, Color c) {
        Mascota m = new Mascota(nombre, c);
        mascotas.add(m);
        modelo.addElement(m);
        lista.setSelectedValue(m, true);
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Mascota m = seleccionada;
            if (m == null) return;
            int cx = 190, cy = 210;
            g.setColor(m.color);
            g.fillOval(cx - 110, cy - 100, 220, 200);
            g.fillOval(cx - 105, cy - 140, 60, 80);
            g.fillOval(cx + 45, cy - 140, 60, 80);
            g.setColor(Color.WHITE);
            boolean durmiendo = m.energia < 20;
            if (durmiendo) { g.setStroke(new BasicStroke(4)); g.drawLine(cx - 55, cy - 20, cx - 25, cy - 20); g.drawLine(cx + 25, cy - 20, cx + 55, cy - 20); }
            else { g.fillOval(cx - 60, cy - 45, 40, 44); g.fillOval(cx + 20, cy - 45, 40, 44); g.setColor(Color.BLACK); g.fillOval(cx - 46, cy - 30, 16, 18); g.fillOval(cx + 34, cy - 30, 16, 18); }
            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(4));
            if (m.felicidad > 60) g.drawArc(cx - 40, cy + 10, 80, 50, 200, 140);
            else if (m.felicidad > 30) g.drawLine(cx - 30, cy + 40, cx + 30, cy + 40);
            else g.drawArc(cx - 40, cy + 35, 80, 50, 20, 140);
            g.setFont(new Font("SansSerif", Font.BOLD, 24));
            g.setColor(new Color(0x4B1F7E));
            g.drawString(m.nombre + (durmiendo ? "  (zzz…)" : ""), cx - 70, cy + 140);
            barra(g, "energía", m.energia, 430, 80, new Color(0x3B82F6));
            barra(g, "hambre", m.hambre, 430, 140, new Color(0xC73A1F));
            barra(g, "felicidad", m.felicidad, 430, 200, new Color(0xE0A100));
            g.setFont(new Font("Consolas", Font.PLAIN, 13));
            g.setColor(Color.DARK_GRAY);
            String[] estado = {"// Estado de este objeto", "Mascota " + m.nombre.toLowerCase() + " = new Mascota(\"" + m.nombre + "\");",
                               m.nombre.toLowerCase() + ".energia   = " + m.energia, m.nombre.toLowerCase() + ".hambre    = " + m.hambre,
                               m.nombre.toLowerCase() + ".felicidad = " + m.felicidad, m.nombre.toLowerCase() + ".edad      = " + m.edad + " s"};
            for (int i = 0; i < estado.length; i++) g.drawString(estado[i], 430, 290 + i * 20);
        }

        void barra(Graphics2D g, String t, int v, int x, int y, Color c) {
            g.setColor(Color.DARK_GRAY);
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.drawString(t + ": " + v, x, y - 6);
            g.setColor(new Color(0xEEEEEE));
            g.fillRoundRect(x, y, 240, 20, 10, 10);
            g.setColor(c);
            g.fillRoundRect(x, y, 240 * v / 100, 20, 10, 10);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MascotaVirtual().setVisible(true));
    }
}

/** La clase: el molde. Cada objeto creado con new tiene sus propios valores de los atributos. */
class Mascota {
    // Atributos (estado)
    String nombre;
    Color color;
    int energia = 80, hambre = 30, felicidad = 70, edad;

    // Constructor
    Mascota(String nombre, Color color) {
        this.nombre = nombre;
        this.color = color;
    }

    // Métodos (comportamiento)
    void alimentar() { hambre = limitar(hambre - 25); energia = limitar(energia + 5); }
    void jugar() { felicidad = limitar(felicidad + 20); energia = limitar(energia - 15); hambre = limitar(hambre + 10); }
    void dormir() { energia = limitar(energia + 40); hambre = limitar(hambre + 5); }

    void pasarTiempo() {
        edad++;
        hambre = limitar(hambre + 2);
        energia = limitar(energia - 1);
        felicidad = limitar(felicidad - (hambre > 70 ? 3 : 1));
    }

    private int limitar(int v) { return Math.max(0, Math.min(100, v)); }

    @Override public String toString() { return nombre + "  ⚡" + energia + "  ☺" + felicidad; }
}
