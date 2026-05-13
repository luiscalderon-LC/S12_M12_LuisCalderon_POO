package vallegrande.edu.pe.pantallaprincipal.controller;

import vallegrande.edu.pe.pantallaprincipal.model.dao.ClienteDAO;
import vallegrande.edu.pe.pantallaprincipal.model.entity.Cliente;
import vallegrande.edu.pe.pantallaprincipal.view.ClienteCrudView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ClienteController {

    private ClienteCrudView view;
    private ClienteDAO dao;

    public ClienteController(ClienteCrudView view) {
        this.view = view;
        this.dao = new ClienteDAO();

        listar();

        view.btnAgregar.addActionListener(e -> agregar());
        view.btnEditar.addActionListener(e -> editar());
        view.btnEliminar.addActionListener(e -> eliminar());
        view.btnActualizar.addActionListener(e -> listar());
        view.btnVolver.addActionListener(e -> view.dispose());

        view.tablaClientes.getSelectionModel().addListSelectionListener(e -> cargarFila());
    }

    private void listar() {
        DefaultTableModel modelo = view.modeloTabla;
        modelo.setRowCount(0);

        List<Cliente> lista = dao.listar();

        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getCorreo(),
                    c.getTelefono()
            });
        }

        view.lblContador.setText("Total de registros: " + modelo.getRowCount());
    }

    private void agregar() {
        if (validarCampos()) {
            Cliente c = new Cliente();

            c.setNombre(view.txtNombre.getText());
            c.setApellido(view.txtApellido.getText());
            c.setCorreo(view.txtCorreo.getText());
            c.setTelefono(view.txtTelefono.getText());

            if (dao.agregar(c)) {
                JOptionPane.showMessageDialog(view, "Cliente guardado correctamente");
                limpiar();
                listar();
            }
        }
    }

    private void editar() {
        if (view.txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione un cliente");
            return;
        }

        if (validarCampos()) {
            Cliente c = new Cliente();

            c.setId(Integer.parseInt(view.txtId.getText()));
            c.setNombre(view.txtNombre.getText());
            c.setApellido(view.txtApellido.getText());
            c.setCorreo(view.txtCorreo.getText());
            c.setTelefono(view.txtTelefono.getText());

            if (dao.editar(c)) {
                JOptionPane.showMessageDialog(view, "Cliente actualizado correctamente");
                limpiar();
                listar();
            }
        }
    }

    private void eliminar() {
        if (view.txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Seleccione un cliente");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                view,
                "¿Está seguro de eliminar este cliente?",
                "Confirmación",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(view.txtId.getText());

            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(view, "Cliente eliminado correctamente");
                limpiar();
                listar();
            }
        }
    }

    private void cargarFila() {
        int fila = view.tablaClientes.getSelectedRow();

        if (fila >= 0) {
            view.txtId.setText(view.tablaClientes.getValueAt(fila, 0).toString());
            view.txtNombre.setText(view.tablaClientes.getValueAt(fila, 1).toString());
            view.txtApellido.setText(view.tablaClientes.getValueAt(fila, 2).toString());
            view.txtCorreo.setText(view.tablaClientes.getValueAt(fila, 3).toString());
            view.txtTelefono.setText(view.tablaClientes.getValueAt(fila, 4).toString());
        }
    }

    private boolean validarCampos() {
        if (view.txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Ingrese el nombre");
            return false;
        }

        if (view.txtApellido.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Ingrese el apellido");
            return false;
        }

        if (view.txtCorreo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Ingrese el correo");
            return false;
        }

        if (view.txtTelefono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Ingrese el teléfono");
            return false;
        }

        return true;
    }

    private void limpiar() {
        view.txtId.setText("");
        view.txtNombre.setText("");
        view.txtApellido.setText("");
        view.txtCorreo.setText("");
        view.txtTelefono.setText("");
    }
}