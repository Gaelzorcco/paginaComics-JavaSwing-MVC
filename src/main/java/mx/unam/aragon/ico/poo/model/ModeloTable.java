package mx.unam.aragon.ico.poo.model;

import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import java.util.ArrayList;

public class ModeloTable implements TableModel {

    private ArrayList<Comic> tableData;
    private static final int NUMERO_DE_COLUMNAS = 7;


    public ModeloTable(ArrayList<Comic> tableData) {
        this.tableData = tableData;
    }

    @Override
    public int getRowCount() {
        return tableData.size();
    }

    @Override
    public int getColumnCount() {
        return NUMERO_DE_COLUMNAS;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String columnName = "";
        switch (columnIndex) {
            case 0:
                columnName = "Nombre";
                break;
            case 1:
                columnName = "Autor";
                break;
            case 2:
                columnName = "Número";
                break;
            case 3:
                columnName = "Descripción";
                break;
            case 4:
                columnName = "Descontinuado";
                break;
            case 5:
                columnName = "Editorial";
                break;
            case 6:
                columnName = "Estado";
                break;
            default:
                columnName = "NA";
                break;
        }
        return columnName;
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {

        switch (columnIndex) {
            case 0:
                return String.class;

            case 1:
                return String.class;

            case 2:
                return int.class;

            case 3:
                return String.class;

            case 4:
                return Boolean.class;

            case 5:
                return String.class;
            case 6:
                return String.class;

            default:
                return String.class;
        }

    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Comic comic = tableData.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return comic.getNombre();
            case 1:
                return comic.getAutor();
            case 2:
                return comic.getNumDeComic();
            case 3:
                return comic.getDescripcion();
            case 4:
                return comic.isDescontinuado();
            case 5:
                return comic.getEditoriales();
            case 6:
                return comic.getEstado();

            default:
                return "NA";

        }
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {

    }

    @Override
    public void addTableModelListener(TableModelListener l) {

    }

    @Override
    public void removeTableModelListener(TableModelListener l) {

    }

    public void agregarComic(Comic comic) {
        this.tableData.add(comic);
    }

    public Comic getComic(int index) {
        return this.tableData.get(index);
    }

    public void eliminarComic(int filaSeleccionada) {
        this.tableData.remove(filaSeleccionada);
    }


    public ArrayList<Comic> getTableData() {
        return tableData;
    }

    public void setTableData(ArrayList<Comic> tableData) {
        this.tableData = tableData;
    }
}
