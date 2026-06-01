package mx.unam.aragon.ico.poo.controller;

import mx.unam.aragon.ico.poo.model.Comic;
import mx.unam.aragon.ico.poo.model.ComicArchivo;
import mx.unam.aragon.ico.poo.model.ModeloTable;
import mx.unam.aragon.ico.poo.view.Vista;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;


public class ControlPrincipal implements MouseListener, ActionListener {

    private Vista view;
    private ModeloTable modeloTable;
    private String descripcionActual = "";
    private ComicArchivo archivo;

    public ControlPrincipal(Vista view) {
        this.view = view;
        archivo = new ComicArchivo("comicsDB.dat");
        //componentes con addMouseListener

        this.view.getBtnCrearRegistros().addMouseListener(this);
        this.view.getBtnEditarRegistro().addMouseListener(this);
        this.view.getBtnEliminarRegistro().addMouseListener(this);
        this.view.getButtonDescrpcion().addMouseListener(this);
        this.view.getTblTablaDeComics().addMouseListener(this);

        this.view.getMnuMenuAbrir().addActionListener(this);
        this.view.getMnuMenuGuardar().addActionListener(this);
        this.view.getRbTemaClaro().addActionListener(this);
        this.view.getRbTemaOscuro().addActionListener(this);
        this.view.getRbTemaPersonalizado().addActionListener(this);

        //lista predeterminada
        ArrayList<Comic> comics = new ArrayList<>();
        comics.add(new Comic("Absolute Batman", "Scott Snyder", 1,
                "Bruce Wayne no es un multimillonario heredero, sino un ingeniero civil de clase trabajadora que creció en barrios marginados tras la trágica muerte de su padre. ",
                false,
                "DC comics",
                "Nuevo / Sellado"));

        comics.add(new Comic("Ultimate Spider-Man", "Brian Michael Bendis", 1,
                "Un joven Peter Parker lidia con los dramas de la preparatoria mientras descubre sus nuevas habilidades tras ser mordido por una araña genéticamente alterada de Oscorp.",
                false,
                "Marvel Comics",
                "Buen estado"));

        comics.add(new Comic("All-Star Superman", "Grant Morrison", 1,
                "Tras una sobreexposición letal a la radiación solar, el Hombre de Acero descubre que está muriendo y decide realizar sus últimas hazañas para dejar un mundo mejor.",
                true,
                "DC comics",
                "Nuevo / Sellado"));

        comics.add(new Comic("House of X", "Jonathan Hickman", 1,
                "Charles Xavier establece la nueva nación soberana de Krakoa, cambiando para siempre el lugar de los mutantes en el universo y sus reglas de coexistencia con la humanidad.",
                false,
                "Marvel Comics",
                "Buen estado"));

        comics.add(new Comic("Invincible", "Robert Kirkman", 1,
                "Mark Grayson es un adolescente normal con un pequeño detalle: su padre es el superhéroe más poderoso del planeta y él acaba de despertar sus propios poderes.",
                false,
                "Otro",
                "Dañado"));

        modeloTable = new ModeloTable(comics);
        this.view.getTblTablaDeComics().setModel(modeloTable);
        this.ajustarColumnas();
        this.view.getTblTablaDeComics().updateUI();
    }

    public ControlPrincipal() {
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        if (e.getSource() == this.view.getTblTablaDeComics()) {

            int filaSeleccionada = this.view.getTblTablaDeComics().getSelectedRow();

            if (filaSeleccionada != -1) {
                Comic comic = modeloTable.getComic(filaSeleccionada);


                this.view.getTxtNombre().setText(comic.getNombre());
                this.view.getTxtAutor().setText(comic.getAutor());
                this.view.getTxtNumero().setText(String.valueOf(comic.getNumDeComic()));
                this.view.getChekBxDescontinuado().setSelected(comic.isDescontinuado());
                this.view.getCmboEditoriales().setSelectedItem(comic.getEditoriales());
                this.view.getCmboEstado().setSelectedItem(comic.getEstado());
                this.descripcionActual = comic.getDescripcion();
            }
        }

        if (e.getSource() == this.view.getBtnCrearRegistros()) {

            if (this.view.validar() == false) {
                this.view.ventanaFaltaCampos("faltan campos");
                return;
            }

            try {

                Comic comic = new Comic(
                        this.view.getTxtNombre().getText(),
                        this.view.getTxtAutor().getText(),
                        Integer.parseInt(this.view.getTxtNumero().getText().trim()),
                        this.descripcionActual,
                        this.view.getChekBxDescontinuado().isSelected(),
                        this.view.getCmboEditoriales().getSelectedItem().toString(),
                        this.view.getCmboEstado().getSelectedItem().toString()

                );

                modeloTable.agregarComic(comic);
                this.view.getTblTablaDeComics().updateUI();

                this.view.limpiar();
                this.descripcionActual = "";

            } catch (NumberFormatException ex) {
                this.view.ventanaNumero("No es un numero");
            }
        }


        if (e.getSource() == this.view.getBtnEditarRegistro()) {

            int filaSeleccionada = this.view.getTblTablaDeComics().getSelectedRow();

            if (filaSeleccionada == -1) {
                this.view.mostrarError("Por favor, selecciona un cómic de la tabla primero.");
                return;
            }


            if (this.view.validar() == false) {
                this.view.mostrarError("No puedes dejar campos vacíos al editar.");
                return;
            }

            try {


                Comic comicExistente = modeloTable.getComic(filaSeleccionada);

                comicExistente.setNombre(view.getTxtNombre().getText());
                comicExistente.setAutor(view.getTxtAutor().getText());
                comicExistente.setNumDeComic(Integer.parseInt(view.getTxtNumero().getText().trim()));
                comicExistente.setDescripcion(this.descripcionActual);
                comicExistente.setDescontinuado(view.getChekBxDescontinuado().isSelected());
                comicExistente.setEditoriales(view.getCmboEditoriales().getSelectedItem().toString());
                comicExistente.setEstado(view.getCmboEstado().getSelectedItem().toString());


                this.view.getTblTablaDeComics().updateUI();


                this.view.limpiar();
                this.view.getTblTablaDeComics().clearSelection();
                this.descripcionActual = "";
                this.view.mostrarMensaje("El cómic se ha actualizado correctamente.");

            } catch (NumberFormatException ex) {
                this.view.mostrarError("El campo Número debe contener solo números.");
            }
        }

        if (e.getSource() == this.view.getBtnEliminarRegistro()) {


            int filaSeleccionada = this.view.getTblTablaDeComics().getSelectedRow();

            if (filaSeleccionada == -1) {
                this.view.mostrarError("Por favor, selecciona de la tabla el cómic que deseas eliminar.");
                return;
            }

            int respuesta = this.view.respuestaEliminar("¿Estas seguro de eliminarlo?");


            if (respuesta == JOptionPane.YES_OPTION) {

                modeloTable.eliminarComic(filaSeleccionada);

                this.view.getTblTablaDeComics().updateUI();
                this.view.limpiar();
                this.descripcionActual = "";
                this.view.getTblTablaDeComics().clearSelection();
                this.view.mostrarMensaje("El cómic se ha eliminado correctamente.");
            }

        }

        if (e.getSource() == this.view.getButtonDescrpcion()) {


            JTextArea areaTexto = new JTextArea(7, 25);
            areaTexto.setLineWrap(true);
            areaTexto.setWrapStyleWord(true);
            areaTexto.setText(descripcionActual);

            JScrollPane scroll = new JScrollPane(areaTexto);

            int opcion = this.view.descripcionComic(scroll);

            if (opcion == JOptionPane.OK_OPTION) {
                this.descripcionActual = areaTexto.getText().trim();
                System.out.println("Descripción guardada temporalmente.");
            }
        }


    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.view.getMnuMenuGuardar()) {
            System.out.println("Guardar archivo");
            archivo.escribir(modeloTable.getTableData());

            this.view.mostrarMensaje("El archivo se ha guardado correctamente");

        }

        if (e.getSource() == this.view.getMnuMenuAbrir()) {
            System.out.println("Leer archivo");
            modeloTable.setTableData(archivo.leer());
            this.view.getTblTablaDeComics().updateUI();

        }

        // Colores

        if (e.getSource() == this.view.getRbTemaClaro()) {
            this.view.colorOriginal();
        }

        if (e.getSource() == this.view.getRbTemaOscuro()) {
            this.view.colorOscuro();
        }

        if (e.getSource() == this.view.getRbTemaPersonalizado()) {
            this.view.colorChooser();
        }
    }

    private void ajustarColumnas() {

        this.view.getTblTablaDeComics().getColumnModel().getColumn(2).setMinWidth(30);
        this.view.getTblTablaDeComics().getColumnModel().getColumn(2).setPreferredWidth(30);

        this.view.getTblTablaDeComics().getColumnModel().getColumn(3).setMinWidth(300);
        this.view.getTblTablaDeComics().getColumnModel().getColumn(3).setPreferredWidth(300);
    }


}
