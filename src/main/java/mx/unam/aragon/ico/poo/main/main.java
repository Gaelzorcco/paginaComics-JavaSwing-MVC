package mx.unam.aragon.ico.poo.main;

import mx.unam.aragon.ico.poo.controller.ControlPrincipal;
import mx.unam.aragon.ico.poo.view.Vista;

public class main {
    public static void main(String[] args) {

        Vista vista = new Vista();
        ControlPrincipal control = new ControlPrincipal(vista);
    }
}
