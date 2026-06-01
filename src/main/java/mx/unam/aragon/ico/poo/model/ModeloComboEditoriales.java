package mx.unam.aragon.ico.poo.model;

import javax.swing.*;
import javax.swing.event.ListDataListener;
import java.util.ArrayList;

public class ModeloComboEditoriales implements ComboBoxModel {

    private ArrayList<String> editoriales;
    private String selectedItem;

    public ModeloComboEditoriales(ArrayList<String> editoriales) {
        this.editoriales = editoriales;
    }

    public ArrayList<String> getEditoriales() {
        return editoriales;
    }

    public void setEditoriales(ArrayList<String> editoriales) {
        this.editoriales = editoriales;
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

        return editoriales.size();
    }

    @Override
    public Object getElementAt(int index) {
        return editoriales.get(index);
    }

    @Override
    public void addListDataListener(ListDataListener l) {

    }

    @Override
    public void removeListDataListener(ListDataListener l) {

    }
}
