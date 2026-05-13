package vallegrande.edu.pe.pantallaprincipal.view;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    public JButton btnClientes;
    public JButton btnSalir;

    public MainView() {
        setTitle("Pantalla Principal");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Sistema de Gestión", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setOpaque(true);
        titulo.setBackground(new Color(33, 97, 140));
        titulo.setForeground(Color.WHITE);
        titulo.setPreferredSize(new Dimension(600, 80));

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 120, 50, 120));

        JLabel bienvenida = new JLabel("Bienvenido al sistema", SwingConstants.CENTER);
        bienvenida.setFont(new Font("Arial", Font.BOLD, 20));

        btnClientes = new JButton("Gestión de Clientes");
        btnSalir = new JButton("Salir");

        panel.add(bienvenida);
        panel.add(new JLabel("Seleccione un módulo:", SwingConstants.CENTER));
        panel.add(btnClientes);
        panel.add(btnSalir);

        add(titulo, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
    }
}