package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

  private String titulo;
  private int numNivel;
  private String nivelInicial;
  private String nivelActual;
  private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo=titulo;
        this.numNivel= numNivel;
        this.nivelInicial= nivel;
        this.nivelActual= nivel;

        this.personaje= buscarPersonaje();
        if (this.personaje==null){
            throw new RuntimeException("No se encontró el personaje (J) en el nivel");
        }
    }

    public Personaje buscarPersonaje() {

        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.JUGADOR.equals(obtenerCasilla(fila, columna))) {
                    return new Personaje(fila, columna);
                }
            }
        }
        return null;
    }

            



    public String obtenerCasilla(int fila, int columna) {

       int filaActual = 0;
       int colActual = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            String caracter = nivelActual.substring(i, i + 1);
            if (caracter.equals("\n")){
                filaActual++;
                colActual=0;


            } else if (filaActual==fila&& colActual == columna) {
                return caracter;
            }else {
                colActual++;

            }

        }
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (fila<0 || columna<0){
            return;
        }
        int filaActual = 0;
        int colActual = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            String caracter = nivelActual.substring(i,i+1);
            if (caracter.equals("\n")){
                filaActual++;
                colActual= 0;

            } else if (filaActual== fila && columna == colActual) {
                nivelActual = nivelActual.substring(0,i)+casilla+nivelActual.substring(i+1);
                return;




            }else{
                colActual++;
            }


        }
    }

    public boolean contiene(int fila, int columna) {
        if (fila>0 || columna>0){
            return true;
        }else {

            return false;
        }

    }

    public int getFilas() {
        int numFilas = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            String caracter = nivelActual.substring(i,i+1);
            if (caracter.equals("\n")){
                numFilas++;

            }

        }
        return numFilas;
    }

    public int getColumnas() {
        int numColumas = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            String caracter = nivelActual.substring(i,i+1);
            if (caracter.equals("\n")){
                return numColumas;

            }else {
                numColumas++;
            }

        }

        return numColumas;
    }

    public boolean estaTerminada() {
        for (int i = 0; i < nivelActual.length(); i++) {
            String caracter = nivelActual.substring(i,i+1);
            if (caracter.equals(Const.JUGADOR)) {
                return false;
            }

        }
        return true;
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada()) {
            return false;
        }
        int dFila = 0;
        int dCol = 0;
        switch (accion) {
            case "W" -> dFila = -1;
            case "A" -> dCol = -1;
            case "S" -> dFila = 1;
            case "D" -> dCol = 1;
            default -> {
                return false;
            }
        }
        int filaSig = personaje.getFila() + dFila;
        int colSig = personaje.getColumna() + dCol;
        String casillaSiguiente = obtenerCasilla(filaSig, colSig);

        if (casillaSiguiente == null) {
            return false;
        }
        if (casillaSiguiente.equals(Const.LIBRE)) {
            modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
            modificarCasilla(filaSig, colSig, Const.JUGADOR);
            personaje.setFila(filaSig);
            personaje.setColumna(colSig);
            return true;
        } else if (casillaSiguiente.equals(Const.PIEDRA)) {
            int filaPost = filaSig + dFila;
            int colPost = colSig + dCol;
            String casillaPosterior = obtenerCasilla(filaPost, colPost);
            if (casillaPosterior != null && (casillaPosterior.equals(Const.LIBRE) || casillaPosterior.equals(Const.DESTINO))) {
                if (casillaPosterior.equals(Const.DESTINO) ){
                    modificarCasilla(filaPost,colPost,Const.COLOCADA);

                }else{
                    modificarCasilla(filaPost,colPost,Const.PIEDRA);
                }
                modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
                modificarCasilla(filaSig,colSig,Const.JUGADOR);
                personaje.setFila(filaSig);
                personaje.setColumna(colSig);
                return true;
            }


        }

        return false;

    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                GUI.mostrarCasilla(obtenerCasilla(fila,columna));

            }
            GUI.nuevaLinea();

        }
        




    }

    public void gestionarAccion(String accion) {
        if (accion == null){
            return;
        }
        switch (accion){
            case "W","A","S","D" -> {
                if (mover(accion)){
                    GUI.mostrarMensaje("Te has desplazado a la fila"+ personaje.getFila()+","+ "columna"+ personaje.getColumna()+ ".");
                    GUI.nuevaLinea();
                }
            }
            case "0" -> {

            }
            default -> {
                GUI.mostrarMensaje("Accion Desconocida");
                GUI.nuevaLinea();
            }
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        this.nivelActual= this.nivelInicial;
        this.personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel siguiente = Util.generarNivel(this.numNivel+1);
        if (siguiente != null){
            this.titulo = siguiente.titulo;
            this.numNivel = siguiente.getNumNivel();
            this.nivelInicial = siguiente.getNivelInicial();
            this.nivelActual = siguiente.getNivelInicial();
            this.personaje = buscarPersonaje();
        }

    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
