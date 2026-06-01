package mx.unam.aragon.ico.poo.model;

import java.io.Serializable;

public class Comic implements Serializable {
    private String nombre;
    private String autor;
    private int numDeComic;
    private String descripcion;
    private boolean descontinuado;
    private String editoriales;
    private String estado;


    public Comic() {
    }

    public Comic(String nombre, String autor, int numDeComic, String descripcion, boolean descontinuado, String editoriales, String estado) {
        this.nombre = nombre;
        this.autor = autor;
        this.numDeComic = numDeComic;
        this.descripcion = descripcion;
        this.descontinuado = descontinuado;
        this.editoriales = editoriales;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumDeComic() {
        return numDeComic;
    }

    public void setNumDeComic(int numDeComic) {
        this.numDeComic = numDeComic;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isDescontinuado() {
        return descontinuado;
    }

    public void setDescontinuado(boolean descontinuado) {
        this.descontinuado = descontinuado;
    }

    public String getEditoriales() {
        return editoriales;
    }

    public void setEditoriales(String editoriales) {
        this.editoriales = editoriales;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Comic{" +
                "nombre='" + nombre + '\'' +
                ", autor='" + autor + '\'' +
                ", numDeComic=" + numDeComic +
                ", descripcion='" + descripcion + '\'' +
                ", descontinuado=" + descontinuado +
                ", editoriales='" + editoriales + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}