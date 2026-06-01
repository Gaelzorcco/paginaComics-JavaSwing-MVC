package mx.unam.aragon.ico.poo.model;

import java.io.*;
import java.util.ArrayList;

public class ComicArchivo {
    private String ruta;

    public ComicArchivo(String ruta) {
        this.ruta = ruta;
    }

    public void escribir(ArrayList<Comic> listaComics) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(this.ruta))) {

            salida.writeObject(listaComics);
            System.out.println("el comic se guardo correctamente");


        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException ioe) {
            System.out.println(ioe.getMessage());

        }
    }

    public ArrayList<Comic> leer() {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(this.ruta))) {

            ArrayList<Comic> leido = (ArrayList<Comic>) entrada.readObject();

            return leido;


        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (IOException ioe) {

            System.out.println(ioe.getMessage());

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }


}
