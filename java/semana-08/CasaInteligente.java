import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 8 · Interfaces.
 * El panel de una casa inteligente. Las interfaces Encendible, Regulable y Programable son
 * contratos: cada dispositivo implementa las que necesita (una clase puede implementar varias).
 * El panel arma sus controles preguntando con instanceof qué contratos cumple cada objeto.
 * Ejecutar: java CasaInteligente.java
 */
public class CasaInteligente extends JFrame {
    final List<Dispositivo> dispositivos = new ArrayList<>();
    final JPanel tarjetas = new JPanel(new GridLayout(0, 3, 12, 12));
    final JLabel consumo = new JLabel(" ");

    CasaInteligente() {
        super("Semana 8 · Casa inteligente con interfaces");
        dispositivos.add(new Bombillo("Bombillo sala"));
        dispositivos.add(new Bombillo("Bombillo cuarto"));
        dispositivos.add(new AireAcondicionado("Aire del estudio"));
        dispositivos.add(new Persiana("Persiana ventana"));
        dispositivos.add(new Cafetera("Cafetera"));
        dispositivos.add(new SensorPuerta("Sensor puerta"));
        tarjetas.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        for (Dispositivo d : dispositivos) tarjetas.add(tarjeta(d));
        JButton todo = new JButton("Apagar todo lo Encendible");
        todo.addActionListener(e -> {
            for (Dispositivo d : dispositivos) if (d instanceof Encendible en) en.apagar();
            refrescar();
        });
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        arriba.add(todo);
        arriba.add(new JLabel("Cada tarjeta muestra los botones de las interfaces que implementa ese objeto."));
        consumo.setFont(new Font("SansSerif", Font.BOLD, 15));
        consumo.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(tarjetas, BorderLayout.CENTER);
        add(consumo, BorderLayout.SOUTH);
        setSize(1040, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ((Encendible) dispositivos.get(0)).encender();
        ((Regulable) dispositivos.get(0)).setNivel(70);
        ((Encendible) dispositivos.get(2)).encender();
        ((Programable) dispositivos.get(4)).programar("06:30");
        refrescar();
    }

    JPanel tarjeta(Dispositivo d) {
        JPanel p = new JPanel(new BorderLayout(4, 4));
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0x4B1F7E), 2, true), BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        JLabel titulo = new JLabel(d.getNombre());
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel contratos = new JLabel(d.contratos());
        contratos.setFont(new Font("Consolas", Font.PLAIN, 11));
        contratos.setForeground(new Color(0x0F7570));
        JPanel cab = new JPanel(new GridLayout(2, 1));
        cab.setOpaque(false);
        cab.add(titulo); cab.add(contratos);
        JLabel estado = new JLabel();
        estado.setFont(new Font("SansSerif", Font.PLAIN, 14));
        estado.setName("estado");
        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 4));
        if (d instanceof Encendible en) {
            JToggleButton b = new JToggleButton("Encender/Apagar");
            b.addActionListener(e -> { if (en.estaEncendido()) en.apagar(); else en.encender(); refrescar(); });
            controles.add(b);
        }
        if (d instanceof Regulable r) {
            JSlider s = new JSlider(0, 100, r.getNivel());
            s.setPreferredSize(new Dimension(150, 30));
            s.addChangeListener(e -> { r.setNivel(s.getValue()); refrescar(); });
            controles.add(s);
        }
        if (d instanceof Programable pr) {
            JButton b = new JButton("Programar");
            b.addActionListener(e -> { String h = JOptionPane.showInputDialog(this, "Hora (HH:MM):", "07:00"); if (h != null) { pr.programar(h); refrescar(); } });
            controles.add(b);
        }
        p.add(cab, BorderLayout.NORTH);
        p.add(estado, BorderLayout.CENTER);
        p.add(controles, BorderLayout.SOUTH);
        p.putClientProperty("dispositivo", d);
        return p;
    }

    void refrescar() {
        double total = 0;
        for (Component c : tarjetas.getComponents()) {
            JPanel p = (JPanel) c;
            Dispositivo d = (Dispositivo) p.getClientProperty("dispositivo");
            for (Component x : p.getComponents()) if ("estado".equals(x.getName())) ((JLabel) x).setText("<html>" + d.estado() + "</html>");
            boolean on = d instanceof Encendible en && en.estaEncendido();
            p.setBackground(on ? new Color(0xFFF6D6) : new Color(0xF4EFFA));
            if (d instanceof ConsumeEnergia ce) total += ce.consumoWatts();
        }
        consumo.setText("Consumo total de los que implementan ConsumeEnergia: " + String.format("%.0f", total) + " W");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CasaInteligente().setVisible(true));
    }
}

// ---------- Interfaces: contratos que una clase promete cumplir ----------
interface Encendible { void encender(); void apagar(); boolean estaEncendido(); }
interface Regulable { void setNivel(int nivel); int getNivel(); }
interface Programable { void programar(String hora); }
interface ConsumeEnergia {
    double consumoWatts();
    default String etiquetaEnergia() { return consumoWatts() < 50 ? "A" : consumoWatts() < 500 ? "B" : "C"; }   // método default
}

abstract class Dispositivo {
    private final String nombre;
    Dispositivo(String n) { nombre = n; }
    String getNombre() { return nombre; }
    abstract String estado();

    String contratos() {
        List<String> l = new ArrayList<>();
        for (Class<?> i : getClass().getInterfaces()) l.add(i.getSimpleName());
        return "implements " + String.join(", ", l);
    }
}

class Bombillo extends Dispositivo implements Encendible, Regulable, ConsumeEnergia {
    private boolean on; private int brillo = 100;
    Bombillo(String n) { super(n); }
    public void encender() { on = true; } public void apagar() { on = false; } public boolean estaEncendido() { return on; }
    public void setNivel(int n) { brillo = n; } public int getNivel() { return brillo; }
    public double consumoWatts() { return on ? 9 * brillo / 100.0 : 0; }
    String estado() { return on ? "💡 Encendido al " + brillo + " %" : "Apagado"; }
}

class AireAcondicionado extends Dispositivo implements Encendible, Regulable, Programable, ConsumeEnergia {
    private boolean on; private int potencia = 50; private String hora = "—";
    AireAcondicionado(String n) { super(n); }
    public void encender() { on = true; } public void apagar() { on = false; } public boolean estaEncendido() { return on; }
    public void setNivel(int n) { potencia = n; } public int getNivel() { return potencia; }
    public void programar(String h) { hora = h; }
    public double consumoWatts() { return on ? 300 + 9 * potencia : 0; }
    String estado() { return (on ? "Enfriando a " + (26 - potencia / 10) + " °C" : "Apagado") + "<br>se enciende a las " + hora + " · energía " + etiquetaEnergia(); }
}

class Persiana extends Dispositivo implements Regulable {
    private int apertura = 30;
    Persiana(String n) { super(n); }
    public void setNivel(int n) { apertura = n; } public int getNivel() { return apertura; }
    String estado() { return "Abierta al " + apertura + " %<br>(no es Encendible: no tiene botón de encendido)"; }
}

class Cafetera extends Dispositivo implements Encendible, Programable, ConsumeEnergia {
    private boolean on; private String hora = "—";
    Cafetera(String n) { super(n); }
    public void encender() { on = true; } public void apagar() { on = false; } public boolean estaEncendido() { return on; }
    public void programar(String h) { hora = h; }
    public double consumoWatts() { return on ? 900 : 0; }
    String estado() { return (on ? "☕ Preparando café" : "En espera") + "<br>programada a las " + hora; }
}

class SensorPuerta extends Dispositivo {
    SensorPuerta(String n) { super(n); }
    String estado() { return "Puerta " + (System.currentTimeMillis() / 5000 % 2 == 0 ? "cerrada" : "abierta") + "<br>(no implementa ninguna interfaz de control)"; }
}
