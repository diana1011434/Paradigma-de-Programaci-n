import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 7 · Polimorfismo.
 * Una arena de combate por turnos. El juego guarda a todos en una List<Personaje> y solo llama
 * a atacar(objetivo) y recibirDanio(d): Guerrero, Mago, Arquero y Sanador responden de forma
 * distinta a la misma llamada. Ese es el polimorfismo: un mensaje, muchas formas.
 * Ejecutar: java ArenaPolimorfica.java
 */
public class ArenaPolimorfica extends JFrame {
    final List<Personaje> equipoA = new ArrayList<>(), equipoB = new ArrayList<>();
    final DefaultListModel<String> bitacora = new DefaultListModel<>();
    final JList<String> lista = new JList<>(bitacora);
    final Lienzo lienzo = new Lienzo();
    final Random azar = new Random(11);
    int turno;
    final Timer reloj = new Timer(700, e -> ronda());

    ArenaPolimorfica() {
        super("Semana 7 · Arena polimórfica");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton uno = new JButton("Un turno"), auto = new JButton("▶ / ❚❚ automático"), nueva = new JButton("Nueva batalla");
        arriba.add(uno); arriba.add(auto); arriba.add(nueva);
        uno.addActionListener(e -> ronda());
        auto.addActionListener(e -> { if (reloj.isRunning()) reloj.stop(); else reloj.start(); });
        nueva.addActionListener(e -> nueva());
        lista.setFont(new Font("Consolas", Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(lista);
        sp.setPreferredSize(new Dimension(420, 300));
        sp.setBorder(BorderFactory.createTitledBorder("Bitácora: p.atacar(objetivo)"));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(sp, BorderLayout.EAST);
        setSize(1080, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        nueva();
        for (int i = 0; i < 6; i++) ronda();
    }

    void nueva() {
        reloj.stop();
        equipoA.clear(); equipoB.clear(); bitacora.clear(); turno = 0;
        equipoA.add(new Guerrero("Ária")); equipoA.add(new Mago("Lumen")); equipoA.add(new Sanador("Vida"));
        equipoB.add(new Arquero("Flecha")); equipoB.add(new Guerrero("Roca")); equipoB.add(new Mago("Niebla"));
        lienzo.repaint();
    }

    static List<Personaje> vivos(List<Personaje> l) { return l.stream().filter(Personaje::vivo).toList(); }

    void ronda() {
        List<Personaje> atacantes = turno % 2 == 0 ? equipoA : equipoB, rivales = turno % 2 == 0 ? equipoB : equipoA;
        if (vivos(equipoA).isEmpty() || vivos(equipoB).isEmpty()) { reloj.stop(); return; }
        List<Personaje> va = vivos(atacantes), vr = vivos(rivales);
        Personaje p = va.get(azar.nextInt(va.size()));
        Personaje objetivo = p instanceof Sanador ? masHerido(va) : vr.get(azar.nextInt(vr.size()));
        String r = p.atacar(objetivo, azar);                      // llamada polimórfica
        bitacora.addElement(String.format("%-8s(%-8s) → %s", p.getNombre(), p.getClass().getSimpleName(), r));
        lista.ensureIndexIsVisible(bitacora.size() - 1);
        turno++;
        if (vivos(equipoA).isEmpty()) bitacora.addElement("★ Ganó el equipo morado");
        if (vivos(equipoB).isEmpty()) bitacora.addElement("★ Ganó el equipo verde");
        lienzo.repaint();
    }

    static Personaje masHerido(List<Personaje> l) {
        Personaje m = l.get(0);
        for (Personaje p : l) if ((double) p.vida / p.vidaMaxima < (double) m.vida / m.vidaMaxima) m = p;
        return m;
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(0xF4EFFA));
            g.fillRect(0, 0, getWidth(), getHeight());
            equipo(g, equipoA, 40, new Color(0x0F7570), "Equipo verde");
            equipo(g, equipoB, getWidth() - 220, new Color(0x7A4FB0), "Equipo morado");
            g.setFont(new Font("SansSerif", Font.BOLD, 40));
            g.setColor(new Color(0xC73A1F));
            g.drawString("VS", getWidth() / 2 - 26, getHeight() / 2);
        }

        void equipo(Graphics2D g, List<Personaje> l, int x, Color c, String nombre) {
            g.setColor(c);
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString(nombre, x, 30);
            for (int i = 0; i < l.size(); i++) {
                Personaje p = l.get(i);
                int y = 50 + i * 125;
                g.setColor(p.vivo() ? p.color() : Color.LIGHT_GRAY);
                g.fillOval(x + 10, y, 50, 50);
                g.fillRoundRect(x, y + 48, 70, 50, 20, 20);
                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 22));
                g.drawString(p.simbolo(), x + 25, y + 34);
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.BOLD, 13));
                g.drawString(p.getNombre() + " · " + p.getClass().getSimpleName(), x + 80, y + 30);
                g.setColor(new Color(0xDDDDDD));
                g.fillRoundRect(x + 80, y + 40, 110, 12, 8, 8);
                g.setColor(p.vida > p.vidaMaxima / 3 ? new Color(0x0F7570) : new Color(0xC73A1F));
                g.fillRoundRect(x + 80, y + 40, 110 * Math.max(0, p.vida) / p.vidaMaxima, 12, 8, 8);
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 12));
                g.drawString(p.vivo() ? p.vida + " / " + p.vidaMaxima : "fuera de combate", x + 80, y + 70);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArenaPolimorfica().setVisible(true));
    }
}

abstract class Personaje {
    private final String nombre;
    protected int vida;
    protected final int vidaMaxima;

    Personaje(String nombre, int vida) { this.nombre = nombre; this.vida = vida; this.vidaMaxima = vida; }

    abstract String atacar(Personaje objetivo, Random azar);
    abstract Color color();
    abstract String simbolo();

    /** Cada subclase puede cambiar cómo recibe el daño. */
    int recibirDanio(int d) { vida = Math.max(0, vida - d); return d; }

    boolean vivo() { return vida > 0; }
    String getNombre() { return nombre; }
}

class Guerrero extends Personaje {
    Guerrero(String n) { super(n, 140); }
    @Override String atacar(Personaje o, Random r) { int d = o.recibirDanio(14 + r.nextInt(8)); return "espadazo a " + o.getNombre() + ": −" + d; }
    @Override int recibirDanio(int d) { return super.recibirDanio(d * 2 / 3); }     // armadura: recibe menos
    @Override Color color() { return new Color(0x8A5A2B); }
    @Override String simbolo() { return "⚔"; }
}

class Mago extends Personaje {
    Mago(String n) { super(n, 85); }
    @Override String atacar(Personaje o, Random r) {
        boolean critico = r.nextInt(4) == 0;
        int d = o.recibirDanio(critico ? 40 : 18);
        return (critico ? "¡bola de fuego crítica! " : "rayo arcano ") + "a " + o.getNombre() + ": −" + d;
    }
    @Override Color color() { return new Color(0x4B1F7E); }
    @Override String simbolo() { return "✦"; }
}

class Arquero extends Personaje {
    Arquero(String n) { super(n, 100); }
    @Override String atacar(Personaje o, Random r) {
        int d1 = o.recibirDanio(9 + r.nextInt(5)), d2 = o.recibirDanio(9 + r.nextInt(5));
        return "dos flechas a " + o.getNombre() + ": −" + d1 + " y −" + d2;
    }
    @Override Color color() { return new Color(0x2E7D32); }
    @Override String simbolo() { return "➶"; }
}

class Sanador extends Personaje {
    Sanador(String n) { super(n, 90); }
    @Override String atacar(Personaje aliado, Random r) {           // "atacar" para el sanador es curar
        int antes = aliado.vida;
        aliado.vida = Math.min(aliado.vidaMaxima, aliado.vida + 22);
        return "cura a " + aliado.getNombre() + ": +" + (aliado.vida - antes);
    }
    @Override Color color() { return new Color(0xE0A100); }
    @Override String simbolo() { return "✚"; }
}
