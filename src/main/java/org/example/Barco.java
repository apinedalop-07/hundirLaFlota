package org.example;

import org.example.utils.Util;

import java.util.Random;
import java.util.Scanner;

public class Barco {

    private int fila;
    private int columna;
    private boolean esVertical;
    private int longitud;
    private int vidas;
    private String colorBarco;

    // region Constructores
    public Barco(int fila, int columna, boolean esVertical, int longitud, int vidas, String colorBarco) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.longitud = longitud;
        if (longitud < Util.LONG_MIN_BARCO){
            this.longitud = Util.LONG_MIN_BARCO;
        }
        if (longitud > Util.LONG_MAX_BARCO){
            this.longitud = Util.LONG_MAX_BARCO;
        }
        this.colorBarco = colorBarco;
        this.vidas = Util.VIDAS_BARCO;
    }

    public Barco(){
        Random generador = new Random();
        this.fila = generador.nextInt(0, Util.ALTURA_TABLERO);
        this.columna = generador.nextInt(0, Util.ANCHURA_TABLERO);
        if (generador.nextInt(0, 2) == 0){
            this.esVertical = true;
        }else {
            this.esVertical = false;
        }
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MAX_BARCO+1);
        this.vidas = Util.VIDAS_BARCO;

        switch (generador.nextInt(0, 5)){
            case 0 -> this.colorBarco = Util.ROJO;
            case 1 -> this.colorBarco = Util.VERDE;
            case 2 -> this.colorBarco = Util.AMARILLO;
            case 3 -> this.colorBarco = Util.MAGENTA;
            case 4 -> this.colorBarco = Util.CIAN;
        }
    }
    //endregion

    // region toString
    @Override
    public String toString() {
        return this.colorBarco + "Barco{" +
                "fila:\"" + fila + "\""+
                ", columna:\"" + columna + "\""+
                ", esVertical:\"" + esVertical + "\""+
                ", longitud:\"" + longitud + "\""+
                ", vidas:\"" + vidas + "\""+
                ", colorBarco:\"" + colorBarco + '\'' + "\""+
                '}'+ Util.RESET;
    }
    // endregion

    // region Metodos

    public boolean estaEn(int fila, int columna){
//        Scanner scanner = new Scanner(System.in);

        if (esVertical) {
            for (int i = 0; i < longitud; i++) {
//                System.out.print("Dame la coordenada x: ");
//                int filUsuario = scanner.nextInt();
//                System.out.println();
//
//                System.out.print("Dame la coordenada y: ");
//                int colUsuario = scanner.nextInt();
//                System.out.println();
//
//                if (fila == filUsuario && columna == colUsuario){
//                   return true;
//                }

                columna++;
            }

        } else {
            for (int i = 0; i < longitud; i++) {
//                System.out.print("Dame la coordenada x: ");
//                int filUsuario = scanner.nextInt();
//                System.out.println();
//
//                System.out.print("Dame la coordenada y: ");
//                int colUsuario = scanner.nextInt();
//                System.out.println();
//
//                if (fila == filUsuario && columna == colUsuario){
//                    return true;
//                }
                fila++;
            }
        }
            return false;
    }

    // endregion
}
