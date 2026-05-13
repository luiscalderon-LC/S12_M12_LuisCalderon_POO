package vallegrande.edu.pe.pantallaprincipal;

import vallegrande.edu.pe.pantallaprincipal.controller.MainController;
import vallegrande.edu.pe.pantallaprincipal.view.MainView;

public class Main {

    public static void main(String[] args) {
        MainView view = new MainView();
        new MainController(view);
        view.setVisible(true);
    }
}