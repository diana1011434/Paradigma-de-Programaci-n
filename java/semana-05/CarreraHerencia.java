import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 5 · Herencia.
 * Una carrera de vehículos. La superclase Vehiculo tiene lo común (nombre, posición,
 * velocidad máxima, avanzar); Carro, Moto y Bicicleta heredan con extends, llaman a super(...)
 * y agregan sus propios atributos (combustible, cilindraje, cansancio del ciclista).
 * Ejecutar: java CarreraHerencia.java
 */
public class CarreraHerencia extends JFrame {
    final List<Vehiculo> competidores = new ArrayList<>();
    final Lienzo lienzo = new Lienzo();
    final JLabel info = new JLabel(" ");
    final Timer reloj = new Timer(60, e -> paso());
    final Random azar = new Random();
    static final int META = 760;

    CarreraHerencia() {
        super("Semana 5 · Carrera con herencia");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton salir = new JButton("¡Arrancar!"), reiniciar = new JButton("Reiniciar");
        arriba.add(salir); arriba.add(reiniciar);
        salir.addActionListener(e -> reloj.start());
        reiniciar.addActionListener(e -> preparar());
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(info, BorderLayout.SOUTH);
        setSize(1000, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        preparar();
        for (int i = 0; i < 40; i++) paso();
        reloj.start();
    }

    void preparar() {
        reloj.stop();
        competidores.clear();
        competidores.add(new Carro("Carro rojo", new Color(0xC73A1F), 9, 40));
        competidores.add(new Moto("Moto", new Color(0xE0A100), 11, 250));
        competidores.add(new Bicicleta("Bicicleta", new Color(0x0F7570), 6));
        competidores.add(new Carro("Carro azul", new Color(0x3B82F6), 8, 25));
        info.setText("Todos son Vehiculo: comparten posicion y avanzar(), pero cada subclase agrega lo suyo.");
        lienzo.repaint();
    }

    void paso() {
        for (Vehiculo v : competidores) if (v.getPosicion() < META) v.avanzar(azar);
        Vehiculo lider = competidores.get(0);
        for (Vehiculo v : competidores) if (v.getPosicion() > lider.getPosicion()) lider = v;
        if (lider.getPosicion() >= META) { reloj.stop(); info.setText("¡Ganó " + lider.getNombre() + "! (" + lider.getClass().getSimpleName() + " extends Vehiculo)"); }
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 0; i < competidores.size(); i++) {
                Vehiculo v = competidores.get(i);
                int y = 20 + i * 105;
                g.setColor(new Color(0x4A4A52));
                g.fillRect(0, y, getWidth(), 80);
                g.setColor(Color.WHITE);
                g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1, new float[]{16, 12}, 0));
                g.drawLine(0, y + 40, getWidth(), y + 40);
                g.setStroke(new BasicStroke(1));
                for (int k = 0; k < 8; k++) { g.setColor(k % 2 == 0 ? Color.WHITE : Color.BLACK); g.fillRect(META + 40, y + k * 10, 10, 10); g.setColor(k % 2 == 0 ? Color.BLACK : Color.WHITE); g.fillRect(META + 50, y + k * 10, 10, 10); }
                v.dibujar(g, 20 + v.getPosicion(), y + 20);
                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString(v.getClass().getSimpleName() + " · " + v.detalle(), 10, y + 76);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CarreraHerencia().setVisible(true));
    }
}

/** Superclase: lo que todos los vehículos tienen en común. */
class Vehiculo {
    private final String nombre;
    protected final Color color;
    protected final int velocidadMaxima;
    private int posicion;

    Vehiculo(String nombre, Color color, int velocidadMaxima) {
        this.nombre = nombre;
        this.color = color;
        this.velocidadMaxima = velocidadMaxima;
    }

    void avanzar(Random azar) { posicion += 1 + azar.nextInt(velocidadMaxima); }

    protected void mover(int pasos) { posicion += pasos; }

    void dibujar(Graphics2D g, int x, int y) {
        g.setColor(color);
        g.fillRoundRect(x, y, 60, 30, 10, 10);
    }

    String detalle() { return "vel. máx " + velocidadMaxima; }

    String getNombre() { return nombre; }
    int getPosicion() { return posicion; }
}

class Carro extends Vehiculo {
    private double combustible;

    Carro(String nombre, Color color, int velocidad, double combustible) {
        super(nombre, color, velocidad);          // inicializa la parte heredada
        this.combustible = combustible;
    }

    @Override void avanzar(Random azar) {
        if (combustible <= 0) { mover(1); return; }    // sin gasolina va muy lento
        super.avanzar(azar);
        combustible -= 0.4;
    }

    @Override void dibujar(Graphics2D g, int x, int y) {
        g.setColor(color);
        g.fillRoundRect(x, y + 8, 70, 26, 12, 12);
        g.fillRoundRect(x + 14, y - 4, 38, 20, 10, 10);
        g.setColor(Color.BLACK);
        g.fillOval(x + 8, y + 26, 16, 16);
        g.fillOval(x + 46, y + 26, 16, 16);
    }

    @Override String detalle() { return super.detalle() + " · combustible " + String.format("%.1f", Math.max(combustible, 0)) + " L"; }
}

class Moto extends Vehiculo {
    private final int cilindraje;

    Moto(String nombre, Color color, int velocidad, int cilindraje) {
        super(nombre, color, velocidad);
        this.cilindraje = cilindraje;
    }

    @Override void avanzar(Random azar) {
        if (azar.nextInt(10) == 0) return;           // a veces frena en las curvas
        super.avanzar(azar);
    }

    @Override void dibujar(Graphics2D g, int x, int y) {
        g.setColor(Color.BLACK);
        g.fillOval(x, y + 18, 22, 22);
        g.fillOval(x + 40, y + 18, 22, 22);
        g.setColor(color);
        g.fillRoundRect(x + 10, y + 6, 40, 18, 10, 10);
        g.fillOval(x + 22, y - 8, 16, 16);
    }

    @Override String detalle() { return super.detalle() + " · " + cilindraje + " cc"; }
}

class Bicicleta extends Vehiculo {
    private double cansancio;

    Bicicleta(String nombre, Color color, int velocidad) { super(nombre, color, velocidad); }

    @Override void avanzar(Random azar) {
        int extra = cansancio < 30 ? 3 : 0;          // empieza con todo
        mover(extra);
        super.avanzar(azar);
        cansancio += 0.5;
    }

    @Override void dibujar(Graphics2D g, int x, int y) {
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(3));
        g.drawOval(x, y + 14, 24, 24);
        g.drawOval(x + 38, y + 14, 24, 24);
        g.setColor(color);
        g.drawLine(x + 12, y + 26, x + 30, y + 8);
        g.drawLine(x + 30, y + 8, x + 50, y + 26);
        g.fillOval(x + 24, y - 10, 14, 14);
        g.setStroke(new BasicStroke(1));
    }

    @Override String detalle() { return super.detalle() + " · cansancio " + String.format("%.0f", cansancio); }
}
