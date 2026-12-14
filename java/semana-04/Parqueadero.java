import java.awt.*;
import javax.swing.*;

/**
 * Semana 4 · Constantes y miembros estáticos.
 * Un parqueadero: CAPACIDAD y TARIFA_MINUTO son constantes (static final), el contador de
 * vehículos y el dinero recaudado son atributos static compartidos por todos los objetos,
 * y cada VehiculoParqueado tiene su propia placa y hora de entrada (atributos de instancia).
 * Ejecutar: java Parqueadero.java
 */
public class Parqueadero extends JFrame {
    final VehiculoParqueado[] puestos = new VehiculoParqueado[VehiculoParqueado.CAPACIDAD];
    final JTextField placa = new JTextField("ABC123", 7);
    final JComboBox<String> tipo = new JComboBox<>(new String[]{"Carro", "Moto"});
    final JLabel info = new JLabel(" ");
    final JLabel estaticos = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    int minutosSimulados;

    Parqueadero() {
        super("Semana 4 · Parqueadero con miembros estáticos");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton entrar = new JButton("Entrar"), avanzar = new JButton("Pasan 30 minutos");
        arriba.add(new JLabel("Placa:")); arriba.add(placa); arriba.add(tipo); arriba.add(entrar); arriba.add(avanzar);
        arriba.add(new JLabel("   Haz clic en un vehículo para registrar su salida."));
        entrar.addActionListener(e -> entrar(placa.getText().trim().toUpperCase(), tipo.getSelectedIndex() == 1));
        avanzar.addActionListener(e -> { minutosSimulados += 30; actualizar("Avanzó el reloj: " + minutosSimulados + " minutos simulados."); });
        lienzo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mousePressed(java.awt.event.MouseEvent e) {
                int i = (e.getY() - 20) / 120 * 5 + (e.getX() - 20) / 150;
                if (i >= 0 && i < puestos.length && puestos[i] != null && (e.getX() - 20) / 150 < 5) salir(i);
            }
        });
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        estaticos.setFont(new Font("Consolas", Font.BOLD, 14));
        estaticos.setForeground(new Color(0x4B1F7E));
        JPanel abajo = new JPanel(new GridLayout(2, 1));
        abajo.setBorder(BorderFactory.createEmptyBorder(6, 14, 8, 14));
        abajo.add(estaticos);
        abajo.add(info);
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);
        setSize(820, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        String[] ejemplo = {"KLM482", "JTR19F", "BOG731", "PLN22C", "MED555", "XYZ903"};
        for (int i = 0; i < ejemplo.length; i++) { entrar(ejemplo[i], ejemplo[i].matches(".*\\d[A-Z]$")); minutosSimulados += 20; }
        salir(2);
    }

    void entrar(String p, boolean moto) {
        if (!p.matches("[A-Z]{3}\\d{2}[A-Z0-9]")) { actualizar("✗ Placa inválida: debe tener 3 letras, 2 números y un número o letra."); return; }
        int libre = -1;
        for (int i = 0; i < puestos.length; i++) {
            if (puestos[i] != null && puestos[i].getPlaca().equals(p)) { actualizar("✗ Ese vehículo ya está adentro."); return; }
            if (puestos[i] == null && libre < 0) libre = i;
        }
        if (libre < 0) { actualizar("✗ Parqueadero lleno (CAPACIDAD = " + VehiculoParqueado.CAPACIDAD + ")."); return; }
        puestos[libre] = new VehiculoParqueado(p, moto, minutosSimulados);
        actualizar("Entró " + p + " al puesto " + (libre + 1) + ". Es el vehículo número " + VehiculoParqueado.getTotalVehiculos() + " del día.");
    }

    void salir(int i) {
        VehiculoParqueado v = puestos[i];
        long cobro = v.registrarSalida(minutosSimulados);
        puestos[i] = null;
        actualizar("Salió " + v.getPlaca() + " después de " + (minutosSimulados - v.getEntrada()) + " min. Paga $" + String.format("%,d", cobro));
    }

    void actualizar(String msg) {
        info.setForeground(msg.startsWith("✗") ? new Color(0xC73A1F) : new Color(0x0F7570));
        info.setText(msg);
        int ocupados = 0;
        for (VehiculoParqueado v : puestos) if (v != null) ocupados++;
        estaticos.setText(String.format("static: totalVehiculos = %d · recaudado = $%,d · ocupados %d/%d · TARIFA_MINUTO = $%d (moto ×%.1f)",
                VehiculoParqueado.getTotalVehiculos(), VehiculoParqueado.getRecaudado(), ocupados, VehiculoParqueado.CAPACIDAD, VehiculoParqueado.TARIFA_MINUTO, VehiculoParqueado.FACTOR_MOTO));
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            setBackground(new Color(0x5E5E66));
            for (int i = 0; i < puestos.length; i++) {
                int x = 20 + (i % 5) * 150, y = 20 + (i / 5) * 120;
                g.setColor(Color.WHITE);
                g.setStroke(new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1, new float[]{10, 6}, 0));
                g.drawRect(x, y, 140, 105);
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString("P" + (i + 1), x + 6, y + 16);
                VehiculoParqueado v = puestos[i];
                if (v == null) continue;
                g.setStroke(new BasicStroke(1));
                g.setColor(v.esMoto() ? new Color(0xE0A100) : new Color(0x7A4FB0));
                if (v.esMoto()) { g.fillRoundRect(x + 45, y + 26, 50, 40, 20, 20); g.setColor(Color.BLACK); g.fillOval(x + 40, y + 56, 18, 18); g.fillOval(x + 82, y + 56, 18, 18); }
                else { g.fillRoundRect(x + 20, y + 26, 100, 44, 18, 18); g.setColor(Color.BLACK); g.fillOval(x + 30, y + 60, 20, 20); g.fillOval(x + 90, y + 60, 20, 20); }
                g.setColor(Color.WHITE);
                g.fillRect(x + 40, y + 82, 60, 18);
                g.setColor(Color.BLACK);
                g.setFont(new Font("Consolas", Font.BOLD, 13));
                g.drawString(v.getPlaca(), x + 46, y + 96);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Parqueadero().setVisible(true));
    }
}

class VehiculoParqueado {
    // Constantes de clase: iguales para todos y no cambian
    public static final int CAPACIDAD = 10;
    public static final int TARIFA_MINUTO = 120;
    public static final double FACTOR_MOTO = 0.5;

    // Atributos estáticos: uno solo, compartido por todos los vehículos
    private static int totalVehiculos;
    private static long recaudado;

    // Atributos de instancia: cada objeto tiene los suyos
    private final String placa;
    private final boolean moto;
    private final int entrada;

    VehiculoParqueado(String placa, boolean moto, int minuto) {
        this.placa = placa;
        this.moto = moto;
        this.entrada = minuto;
        totalVehiculos++;               // se cuenta en la clase, no en el objeto
    }

    long registrarSalida(int minuto) {
        long valor = calcularTarifa(minuto - entrada, moto);
        recaudado += valor;
        return valor;
    }

    /** Método estático: no necesita un objeto para usarse. */
    static long calcularTarifa(int minutos, boolean moto) { return Math.round(Math.max(minutos, 15) * TARIFA_MINUTO * (moto ? FACTOR_MOTO : 1)); }

    static int getTotalVehiculos() { return totalVehiculos; }
    static long getRecaudado() { return recaudado; }
    String getPlaca() { return placa; }
    boolean esMoto() { return moto; }
    int getEntrada() { return entrada; }

}
