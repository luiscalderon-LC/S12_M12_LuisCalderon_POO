package vallegrande.edu.pe.pantallaprincipal.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClienteCrudView extends JFrame {

    public JTextField txtId, txtNombre, txtApellido, txtCorreo, txtTelefono;
    public JButton btnAgregar, btnEditar, btnEliminar, btnActualizar, btnVolver;
    public JTable tablaClientes;
    public DefaultTableModel modeloTabla;
    public JLabel lblContador;

    public ClienteCrudView() {
        setTitle("CRUD Clientes");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Gestión de Clientes", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setOpaque(true);
        titulo.setBackground(new Color(33, 97, 140));
        titulo.setForeground(Color.WHITE);
        titulo.setPreferredSize(new Dimension(950, 70));

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        txtId = new JTextField();
        txtId.setEnabled(false);
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();

        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(txtApellido);
        panelFormulario.add(new JLabel("Correo:"));
        panelFormulario.add(txtCorreo);
        panelFormulario.add(new JLabel("Teléfono:"));
        panelFormulario.add(txtTelefono);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnAgregar = new JButton("Agregar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar");
        btnVolver = new JButton("Volver");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVolver);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Teléfono");

        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tablaClientes);
        scroll.setPreferredSize(new Dimension(900, 250));

        lblContador = new JLabel("Total de registros: 0");
        lblContador.setHorizontalAlignment(SwingConstants.RIGHT);
        lblContador.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 20));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.add(scroll, BorderLayout.CENTER);
        panelInferior.add(lblContador, BorderLayout.SOUTH);

        add(titulo, BorderLayout.NORTH);
        add(panelSuperior, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }
}