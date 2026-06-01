package mx.unam.aragon.ico.poo.view;

import javax.swing.*;
import java.time.LocalDateTime;

public class JLabelReloj extends JLabel implements Runnable {
    private int hora;
    private int minuto;
    private int segundo;
    private boolean enEjecucion;

    public JLabelReloj(String text) {
        super(text);
        LocalDateTime actual = LocalDateTime.now();
        hora = actual.getHour();
        minuto = actual.getMinute();
        segundo = actual.getSecond();
        enEjecucion = true;
    }


    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    public void setSegundo(int segundo) {
        this.segundo = segundo;
    }

    public boolean isEnEjecucion() {
        return enEjecucion;
    }

    public void setEnEjecucion(boolean enEjecucion) {
        this.enEjecucion = enEjecucion;
    }

    public void incrementarSegundo() {
        this.segundo++;
        if (this.segundo >= 60) {
            this.segundo = 0;
            this.incrementarMinuto();
        }
    }

    public void incrementarMinuto() {
        this.minuto++;
        if (this.minuto >= 60) {
            this.minuto = 0;
            this.incrementarHora();
        }
    }

    public void incrementarHora() {
        this.hora++;
        if (this.hora >= 24) {
            this.hora = 0;
        }
    }


    @Override
    public void run() {
        while (enEjecucion) {
            incrementarSegundo();
            setText(hora + ":" + minuto + ":" + segundo);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}
