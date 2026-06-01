package mx.unam.aragon.ico.poo.view;

import lombok.Data;
import mx.unam.aragon.ico.poo.model.ModeloComboEditoriales;
import mx.unam.aragon.ico.poo.model.ModeloComboEstado;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;

public @Data class Vista extends JFrame {
    //Componentes//
    //Paneles
    private JPanel pnlPanelCenter;
    private JPanel pnlPanelNorth;
    private JPanel pnlPanelSouth;
    private JPanel pnlPanelWest;

    private JPanel pnlCentroSur;
    private JPanel pnlVacio;
    private JPanel pnlVacio1;
    //Paneles

    //componentes parte superiror
    private JMenuBar mnuBarMenuNorth;
    private JMenu mnuMenuArchivo;
    private JMenuItem mnuMenuAbrir;
    private JMenuItem mnuMenuGuardar;
    private JMenuItem mnuMenuGuardarComo;
    private JMenu mnuMenuPersonalizar;
    private JRadioButtonMenuItem rbTemaClaro;
    private JRadioButtonMenuItem rbTemaOscuro;
    private JRadioButtonMenuItem rbTemaPersonalizado;
    //componentes parte superiror

    //coponentes con funcion
    private JButton btnCrearRegistros;
    private JButton btnEditarRegistro;
    private JButton btnEliminarRegistro;
    private JTable tblTablaDeComics;
    private JScrollPane scrollPane;
    private JComboBox<String> cmboEstado;

    private JTextField txtNombre;
    private JTextField txtNumero;
    private JTextField txtAutor;
    private JButton buttonDescrpcion; // Que funciona como botón Insertar/Descripción
    private JTextArea txtAreaDescripcion;
    private JCheckBox chekBxDescontinuado;
    private JComboBox<String> cmboEditoriales;
    //coponentes con funcion

    //Labels
    private JLabel lbllabelRegistros;
    private JLabel lblNombre;
    private JLabel lblNumero;
    private JLabel lblAutor;
    private JLabel lblDescripcion;
    private JLabel lblDescontinuado;
    private JLabel lblEditoriales;
    private JLabel lblEstado;
    private JLabelReloj lblReloj;
    //Labels
    //componentes
    private JButton btnLogo;

    public Vista() throws HeadlessException {
        //Configuraciones de la pagina//
        super("Comics table");
        setSize(900, 700); // Aumenté un poco el tamaño por defecto para que luzca mejor
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //Declarar los paneles//
        pnlPanelCenter = new JPanel();
        pnlPanelNorth = new JPanel();
        pnlPanelSouth = new JPanel();
        pnlPanelWest = new JPanel();
        pnlCentroSur = new JPanel();
        pnlVacio = new JPanel();
        pnlVacio1 = new JPanel();


        //Configuracion de paneles
        pnlPanelNorth.setBackground(new Color(110, 175, 158));
        pnlPanelWest.setBackground(new Color(41, 69, 99));
        pnlPanelCenter.setBackground(new Color(0, 0, 0));
        pnlPanelSouth.setBackground(new Color(0, 0, 0));
        pnlVacio.setBackground(new Color(41, 69, 99));
        pnlVacio1.setBackground(new Color(41, 69, 99));


        pnlPanelWest.setLayout(new GridLayout(7, 1));
        pnlPanelNorth.setLayout(new GridLayout(1, 1));
        pnlPanelCenter.setLayout(new BorderLayout());


        // 4 filas x 4 columnas. Los números (10, 5) son el espacio horizontal y vertical entre cajas
        pnlCentroSur.setLayout(new GridLayout(4, 4, 10, 5));
        // borde
        pnlCentroSur.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));


        //Declarar los componentes//
        mnuBarMenuNorth = new JMenuBar();
        mnuMenuArchivo = new JMenu("Archivo");
        mnuMenuPersonalizar = new JMenu("Personalizar");
        lbllabelRegistros = new JLabel(" Opciones de registros");
        btnCrearRegistros = new JButton("Crear");
        btnEditarRegistro = new JButton("Editar");
        btnEliminarRegistro = new JButton("Eliminar");
        scrollPane = new JScrollPane();

        //configuracion tblae
        tblTablaDeComics = new JTable();
        getTblTablaDeComics().setRowHeight(25);

        txtNombre = new JTextField(7);
        txtNumero = new JTextField(7);
        txtAutor = new JTextField(7);
        buttonDescrpcion = new JButton("Insertar");
        chekBxDescontinuado = new JCheckBox();
        mnuMenuAbrir = new JMenuItem("Abrir");
        mnuMenuGuardar = new JMenuItem("Guardar");
        rbTemaClaro = new JRadioButtonMenuItem("Tema Claro (Por defecto)");
        rbTemaOscuro = new JRadioButtonMenuItem("Tema Oscuro");
        rbTemaPersonalizado = new JRadioButtonMenuItem("Color Personalizado...");
        rbTemaClaro.setSelected(true);

        //Gurupo radio button en menu
        ButtonGroup grupoTemas = new ButtonGroup();
        grupoTemas.add(rbTemaClaro);
        grupoTemas.add(rbTemaOscuro);
        grupoTemas.add(rbTemaPersonalizado);


        //combo box editoriales
        cmboEditoriales = new JComboBox<>();
        ArrayList<String> editoriales = new ArrayList<>();
        editoriales.add("Seleccione una editorial:");
        editoriales.add("Marvel");
        editoriales.add("DC comics");
        editoriales.add("Otro");
        ModeloComboEditoriales modeloEditoriales = new ModeloComboEditoriales(editoriales);
        cmboEditoriales.setModel(modeloEditoriales);

        //combo box estado
        cmboEstado = new JComboBox<>();
        ArrayList<String> estado = new ArrayList<>();
        estado.add("Seleccione el estado:");
        estado.add("Nuevo/Sellado");
        estado.add("Buen estado");
        estado.add("Dañado");
        ModeloComboEstado modeloEstado = new ModeloComboEstado(estado);
        cmboEstado.setModel(modeloEstado);


        //labels
        lblNombre = new JLabel("Nombre");
        lblAutor = new JLabel("Autor");
        lblNumero = new JLabel("Número");
        lblDescripcion = new JLabel("Descripción");
        lblDescontinuado = new JLabel("Descontinuado");
        lblEditoriales = new JLabel("Editorial");
        lblEstado = new JLabel("Estado:");

        //reloj
        lblReloj = new JLabelReloj("00:00:00");
        Thread hilo = new Thread(lblReloj);
        hilo.start();


        btnLogo = new JButton(" ");

        //configuracion de ScrollPane//
        scrollPane.setPreferredSize(new Dimension(800, 400));
        scrollPane.setViewportView(tblTablaDeComics);
        Border bordeOrig = scrollPane.getBorder();
        Border espacio = BorderFactory.createEmptyBorder(30, 30, 30, 30);
        Border bordeFinal = BorderFactory.createCompoundBorder(espacio, bordeOrig);
        scrollPane.setOpaque(false);
        scrollPane.setBorder(bordeFinal);


        //Configuracion de label//
        lbllabelRegistros.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbllabelRegistros.setForeground(new Color(255, 255, 255)); // Cambiado a blanco para mejor contraste
        lblReloj.setFont(new Font("Arial", Font.BOLD, 14));


        //Configuracion imagenes//
        URL rutaIconAgregar = getClass().getResource("/iconos/iconoMas.png");
        URL rutaIconEditar = getClass().getResource("/iconos/iconoEditar.png");
        URL rutaIconEliminar = getClass().getResource("/iconos/iconoEliminar.png");
        URL rutaIconLogo = getClass().getResource("/iconos/LogoComic.png");

        if (rutaIconLogo != null) {
            ImageIcon iconoOriginal = new ImageIcon(rutaIconLogo);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(180, 100, java.awt.Image.SCALE_SMOOTH);
            ImageIcon iconoFinal = new ImageIcon(imagenEscalada);
            btnLogo.setIcon(iconoFinal);
        } else {
            System.out.println("No se encontro la imagen del boton Logo Registros");
        }

        if (rutaIconAgregar != null) {
            ImageIcon iconoOriginal = new ImageIcon(rutaIconAgregar);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH);
            ImageIcon iconoFinal = new ImageIcon(imagenEscalada);
            btnCrearRegistros.setIcon(iconoFinal);
        } else {
            System.out.println("No se encontro la imagen del boton Agregar Registros");
        }

        if (rutaIconEditar != null) {
            ImageIcon iconoOriginal = new ImageIcon(rutaIconEditar);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH);
            ImageIcon iconoFinal = new ImageIcon(imagenEscalada);
            btnEditarRegistro.setIcon(iconoFinal);
        } else {
            System.out.println("No se encontro la imagen del boton Editar Registros");
        }

        if (rutaIconEliminar != null) {
            ImageIcon iconoOriginal = new ImageIcon(rutaIconEliminar);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH);
            ImageIcon iconoFinal = new ImageIcon(imagenEscalada);
            btnEliminarRegistro.setIcon(iconoFinal);
        } else {
            System.out.println("No se encontro la imagen del boton Eliminar Registros");
        }


        //Configuracion de los botones
        btnCrearRegistros.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnEditarRegistro.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnEliminarRegistro.setFont(new Font("Segoe UI", Font.BOLD, 18));

        btnCrearRegistros.setBackground(new Color(185, 189, 220));
        btnEditarRegistro.setBackground(new Color(185, 189, 220));
        btnEliminarRegistro.setBackground(new Color(185, 189, 220));
        btnLogo.setBackground(new Color(245, 241, 229));

        btnCrearRegistros.setFocusPainted(false);
        btnEditarRegistro.setFocusPainted(false);
        btnEliminarRegistro.setFocusPainted(false);
        btnLogo.setFocusPainted(false);

        //agregar item a menus
        mnuMenuArchivo.add(mnuMenuAbrir);
        mnuMenuArchivo.add(mnuMenuGuardar);
        mnuMenuPersonalizar.add(rbTemaClaro);
        mnuMenuPersonalizar.add(rbTemaOscuro);
        mnuMenuPersonalizar.add(rbTemaPersonalizado);

        //agragar manus a barmenu
        mnuBarMenuNorth.add(mnuMenuArchivo);
        mnuBarMenuNorth.add(mnuMenuPersonalizar);
        mnuBarMenuNorth.add(Box.createGlue());
        mnuBarMenuNorth.add(lblReloj);

        //agregar componentes al panel West
        pnlPanelWest.add(lbllabelRegistros, 0);
        pnlPanelWest.add(btnCrearRegistros, 1);
        pnlPanelWest.add(btnEditarRegistro, 2);
        pnlPanelWest.add(btnEliminarRegistro, 3);
        pnlPanelWest.add(pnlVacio, 4);
        pnlPanelWest.add(pnlVacio1, 5);
        pnlPanelWest.add(btnLogo, 6);

        //agregar componentes al panel north
        pnlPanelNorth.add(mnuBarMenuNorth, 0);

        // --- MODIFICACIÓN: AGREGANDO ELEMENTOS AL FORMULARIO ---
        // FILA 1: Etiquetas superiores
        pnlCentroSur.add(lblNombre);
        pnlCentroSur.add(lblAutor);
        pnlCentroSur.add(lblNumero);
        pnlCentroSur.add(lblDescripcion);

        // FILA 2: Cajas de texto superiores
        pnlCentroSur.add(txtNombre);
        pnlCentroSur.add(txtAutor);
        pnlCentroSur.add(txtNumero);
        pnlCentroSur.add(buttonDescrpcion);

        // FILA 3: Etiquetas inferiores (Agregamos una etiqueta vacía al final para cuadrar)
        pnlCentroSur.add(lblEditoriales);
        pnlCentroSur.add(lblEstado);
        pnlCentroSur.add(lblDescontinuado);
        pnlCentroSur.add(new JLabel(""));

        // FILA 4: Controles inferiores (Agregamos una etiqueta vacía al final para cuadrar)
        pnlCentroSur.add(cmboEditoriales);
        pnlCentroSur.add(cmboEstado);
        pnlCentroSur.add(chekBxDescontinuado);
        pnlCentroSur.add(new JLabel(""));

        //agrergar componentes al panel center
        pnlPanelCenter.add(scrollPane, BorderLayout.CENTER);
        pnlPanelCenter.add(pnlCentroSur, BorderLayout.SOUTH);

        //Agregar paneles a la ventana//
        getContentPane().add(pnlPanelNorth, BorderLayout.NORTH);
        getContentPane().add(pnlPanelCenter, BorderLayout.CENTER);
        getContentPane().add(pnlPanelSouth, BorderLayout.SOUTH);
        getContentPane().add(pnlPanelWest, BorderLayout.WEST);

        setVisible(true);
    }

    public void limpiar() {
        txtNombre.setText("");
        txtAutor.setText("");
        txtNumero.setText("");
        chekBxDescontinuado.setSelected(false);
        this.cmboEditoriales.setSelectedIndex(0);
        this.cmboEditoriales.repaint();
        this.cmboEstado.setSelectedIndex(0);
        this.cmboEstado.repaint();
    }

    public boolean validar() {
        if (txtNombre.getText().trim().isEmpty() ||
                txtAutor.getText().trim().isEmpty() ||
                txtNumero.getText().trim().isEmpty()) {
            return false;
        }
        if (cmboEditoriales.getSelectedItem() == null || cmboEditoriales.getSelectedIndex() == 0) {
            return false;
        }
        if (cmboEstado.getSelectedItem() == null || cmboEstado.getSelectedIndex() == 0) {
            return false;
        }
        return true;
    }

    public void ventanaNumero(String mensaje) {
        JOptionPane.showMessageDialog(this, "El campo 'Número' debe contener solo números.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        System.out.println(mensaje);
    }

    public void ventanaFaltaCampos(String mensaje) {
        JOptionPane.showMessageDialog(this, "Faltan campos por llenar o seleccionar.", "Error", JOptionPane.ERROR_MESSAGE);
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Mensaje de información", JOptionPane.INFORMATION_MESSAGE);
    }

    public int respuestaEliminar(String mensaje) {
        return JOptionPane.showConfirmDialog(this, "¿Estás seguro de eliminar este cómic de forma permanente?", "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
    }

    public int descripcionComic(JScrollPane scroll) {
        return JOptionPane.showConfirmDialog(
                this, scroll, "Escribe la descripción del cómic:", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
    }

    public void colorOriginal() {
        pnlPanelNorth.setBackground(new Color(110, 175, 158));
        pnlPanelWest.setBackground(new Color(41, 69, 99));
        pnlPanelCenter.setBackground(new Color(0, 0, 0));
        pnlPanelSouth.setBackground(new Color(0, 0, 0));
        pnlVacio.setBackground(new Color(41, 69, 99));
        pnlVacio1.setBackground(new Color(41, 69, 99));

        getTblTablaDeComics().setBackground(Color.WHITE);
        getTblTablaDeComics().setForeground(Color.BLACK);

        getTblTablaDeComics().setSelectionBackground(new Color(57, 105, 138));
        getTblTablaDeComics().setSelectionForeground(Color.WHITE);

        getTblTablaDeComics().getTableHeader().setBackground(new Color(238, 238, 238));
        getTblTablaDeComics().getTableHeader().setForeground(Color.BLACK);

        lbllabelRegistros.setForeground(new Color(255, 255, 255)); // Mantenemos el contraste
        getScrollPane().getViewport().setBackground(new Color(255, 255, 255));
    }

    public void colorOscuro() {
        pnlPanelNorth.setBackground(Color.DARK_GRAY);
        pnlPanelWest.setBackground(Color.BLACK);
        pnlPanelCenter.setBackground(Color.BLACK);
        pnlPanelSouth.setBackground(Color.DARK_GRAY);
        pnlVacio.setBackground(Color.BLACK);
        pnlVacio1.setBackground(Color.BLACK);

        getTblTablaDeComics().setBackground(new Color(43, 43, 43));
        getTblTablaDeComics().setForeground(Color.WHITE);

        getTblTablaDeComics().setSelectionBackground(new Color(115, 115, 115));
        getTblTablaDeComics().setSelectionForeground(Color.WHITE);

        getTblTablaDeComics().getTableHeader().setBackground(Color.DARK_GRAY);
        getTblTablaDeComics().getTableHeader().setForeground(Color.WHITE);

        lbllabelRegistros.setForeground(new Color(255, 255, 255));
        getScrollPane().getViewport().setBackground(new Color(43, 43, 43));
    }

    public void colorChooser() {
        Color colorElegido = JColorChooser.showDialog(this, "Elige el color principal", Color.WHITE);

        if (colorElegido != null) {
            getPnlPanelCenter().setBackground(colorElegido);
            getPnlPanelSouth().setBackground(colorElegido);
            getPnlPanelNorth().setBackground(colorElegido);
            getPnlPanelWest().setBackground(colorElegido);
            getPnlVacio().setBackground(colorElegido);
            getPnlVacio1().setBackground(colorElegido);
        }
    }
}