package mx.unam.aragon.ico.poo.model;

import javax.swing.*;
import javax.swing.event.ListDataListener;
import java.util.ArrayList;

public class ModeloComboEstado implements ComboBoxModel {

    private ArrayList<String> estado;
    private String selectedItem;

    public ModeloComboEstado(ArrayList<String> estado) {

        this.estado = estado;
    }

    public ArrayList<String> getEstado() {
        return estado;
    }

    public void setEstado(ArrayList<String> estado) {
        this.estado = estado;
    }

    @Override
    public void setSelectedItem(Object anItem) {
        selectedItem = (String) anItem;
    }

    @Override
    public Object getSelectedItem() {
        return selectedItem;
    }

    @Override
    public int getSize() {
        return estado.size();
    }

    @Override
    public Object getElementAt(int index) {
        return estado.get(index);
    }

    @Override
    public void addListDataListener(ListDataListener l) {

    }

    @Override
    public void removeListDataListener(ListDataListener l) {

    }
}
