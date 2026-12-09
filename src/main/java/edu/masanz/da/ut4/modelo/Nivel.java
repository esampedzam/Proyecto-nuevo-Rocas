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
        //cuantas filas voy a tener ?
        //cuantas columnas voy a tener ?

        for (int fila = 0; fila <24 ; fila++) {
                
            
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {

        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {
        return false;
    }

    public int getFilas() {
        return 0;
    }

    public int getColumnas() {

        return 0;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return null;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return null;
    }
}
