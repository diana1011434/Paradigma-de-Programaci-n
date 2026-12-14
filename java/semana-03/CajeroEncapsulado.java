import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;

/**
 * Semana 3 · Constructores, modificadores de acceso y encapsulamiento.
 * Un cajero que trabaja con objetos CuentaBancaria. El saldo es private: solo cambia con
 * depositar y retirar, que validan las reglas. Hay constructores sobrecargados y los getters
 * no dejan modificar el historial desde afuera.
 * Ejecutar: java CajeroEncapsulado.java
 */
public class CajeroEncapsulado extends JFrame {
    final List<CuentaBancaria> cuentas = new ArrayList<>();
    final JComboBox<CuentaBancaria> selector = new JComboBox<>();
    final JTextField monto = new JTextField("50000", 10);
    final JLabel saldo = new JLabel(" ", SwingConstants.CENTER);
    final JLabel mensaje = new JLabel(" ");
    final DefaultListModel<String> historial = new DefaultListModel<>();

    CajeroEncapsulado() {
        super("Semana 3 · Cajero con encapsulamiento");
        cuentas.add(new CuentaBancaria("Cuenta de ahorros", 250_000));          // constructor con saldo inicial
        cuentas.add(new CuentaBancaria("Cuenta para el proyecto"));             // constructor sin saldo: usa this(...)
        cuentas.add(new CuentaBancaria("Bolsillo de viaje", 80_000, 500_000));  // con tope máximo
        for (CuentaBancaria c : cuentas) selector.addItem(c);
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton dep = new JButton("depositar()"), ret = new JButton("retirar()"), hack = new JButton("Intentar saldo = 1.000.000");
        arriba.add(selector); arriba.add(new JLabel("Monto:")); arriba.add(monto); arriba.add(dep); arriba.add(ret); arriba.add(hack);
        selector.addActionListener(e -> actualizar(" "));
        dep.addActionListener(e -> operar(true));
        ret.addActionListener(e -> operar(false));
        hack.addActionListener(e -> actualizar("✗ No compila: 'saldo' es private en CuentaBancaria. Solo se puede cambiar con depositar() y retirar()."));
        saldo.setFont(new Font("SansSerif", Font.BOLD, 40));
        saldo.setForeground(new Color(0x4B1F7E));
        mensaje.setFont(new Font("SansSerif", Font.BOLD, 14));
        mensaje.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        JList<String> h = new JList<>(historial);
        h.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(h);
        sp.setBorder(BorderFactory.createTitledBorder("getMovimientos()  (lista de solo lectura)"));
        sp.setPreferredSize(new Dimension(430, 300));
        JTextArea clase = new JTextArea("""
            class CuentaBancaria {
              private final String nombre;
              private double saldo;
              private final double tope;
              private final List<String> movimientos;

              public CuentaBancaria(String n)
              public CuentaBancaria(String n, double saldo)
              public CuentaBancaria(String n, double s, double tope)

              public void depositar(double monto)
              public void retirar(double monto)
              public double getSaldo()
              public List<String> getMovimientos()
              // no hay setSaldo(): a propósito
            }""");
        clase.setEditable(false);
        clase.setFont(new Font("Consolas", Font.PLAIN, 13));
        clase.setBackground(new Color(0xF4EFFA));
        clase.setMargin(new Insets(10, 10, 10, 10));
        JPanel centro = new JPanel(new BorderLayout());
        centro.add(saldo, BorderLayout.NORTH);
        centro.add(clase, BorderLayout.CENTER);
        add(arriba, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(sp, BorderLayout.EAST);
        add(mensaje, BorderLayout.SOUTH);
        setSize(1000, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        cuentas.get(0).depositar(120_000);
        cuentas.get(0).retirar(45_000);
        actualizar("Selecciona una cuenta y opera. Prueba retirar más de lo que hay o un monto negativo.");
    }

    void operar(boolean deposito) {
        CuentaBancaria c = (CuentaBancaria) selector.getSelectedItem();
        double m;
        try { m = Double.parseDouble(monto.getText().trim()); } catch (NumberFormatException e) { actualizar("✗ Escribe un monto numérico."); return; }
        try {
            if (deposito) c.depositar(m); else c.retirar(m);
            actualizar("✓ " + (deposito ? "Depósito" : "Retiro") + " de $" + String.format("%,.0f", m) + " realizado.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            actualizar("✗ La cuenta rechazó la operación: " + ex.getMessage());
        }
    }

    void actualizar(String msg) {
        CuentaBancaria c = (CuentaBancaria) selector.getSelectedItem();
        saldo.setText("$ " + String.format("%,.0f", c.getSaldo()));
        historial.clear();
        for (String s : c.getMovimientos()) historial.addElement(s);
        mensaje.setForeground(msg.startsWith("✗") ? new Color(0xC73A1F) : new Color(0x0F7570));
        mensaje.setText(msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CajeroEncapsulado().setVisible(true));
    }
}

class CuentaBancaria {
    private final String nombre;
    private double saldo;
    private final double tope;
    private final List<String> movimientos = new ArrayList<>();
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    public CuentaBancaria(String nombre) { this(nombre, 0); }

    public CuentaBancaria(String nombre, double saldoInicial) { this(nombre, saldoInicial, Double.MAX_VALUE); }

    public CuentaBancaria(String nombre, double saldoInicial, double tope) {
        if (saldoInicial < 0) throw new IllegalArgumentException("el saldo inicial no puede ser negativo");
        this.nombre = nombre;
        this.saldo = saldoInicial;
        this.tope = tope;
        registrar("apertura", saldoInicial);
    }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("el monto debe ser positivo");
        if (saldo + monto > tope) throw new IllegalStateException("se superaría el tope de $" + String.format("%,.0f", tope));
        saldo += monto;
        registrar("depósito", monto);
    }

    public void retirar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("el monto debe ser positivo");
        if (monto > saldo) throw new IllegalStateException("saldo insuficiente");
        saldo -= monto;
        registrar("retiro", -monto);
    }

    public double getSaldo() { return saldo; }

    /** Devuelve una vista que no se puede modificar: protege el estado interno. */
    public List<String> getMovimientos() { return Collections.unmodifiableList(movimientos); }

    private void registrar(String tipo, double monto) {
        movimientos.add(String.format("%s  %-9s %,12.0f  saldo %,12.0f", LocalTime.now().format(HORA), tipo, monto, saldo));
    }

    @Override public String toString() { return nombre; }
}
