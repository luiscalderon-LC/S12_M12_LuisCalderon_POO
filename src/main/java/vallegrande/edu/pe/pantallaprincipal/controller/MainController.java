package vallegrande.edu.pe.pantallaprincipal.controller;

import vallegrande.edu.pe.pantallaprincipal.view.ClienteCrudView;
import vallegrande.edu.pe.pantallaprincipal.view.MainView;

public class MainController {

    private MainView view;

    public MainController(MainView view) {
        this.view = view;

        view.btnClientes.addActionListener(e -> abrirClientes());
        view.btnSalir.addActionListener(e -> System.exit(0));
    }

    private void abrirClientes() {
        ClienteCrudView clienteView = new ClienteCrudView();
        new ClienteController(clienteView);
        clienteView.setVisible(true);
    }
}