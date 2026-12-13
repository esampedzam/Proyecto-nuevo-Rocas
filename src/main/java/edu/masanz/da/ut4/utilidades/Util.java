package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        String niveles = Const.NIVELES;
        int fila = 0;
        int antesTITS = 0 ;
        int posTITS = -1;
        int postMapa = niveles.length()-1;

        int numNiveles = 0;
        for (int posicion = 0; posicion < niveles.length(); posicion++) {
            String caracter = niveles.substring(posicion,posicion+1);
            if (caracter.equals("-")){
                numNiveles++;
                posicion = posicion+3;
                continue;
            }
            if ( n == numNiveles ){
                if (caracter.equals("\n")){
                    fila++;

                }
                try {
                    if (niveles.substring(posicion-2,posicion-1).equals("-")){
                        antesTITS= posicion;
                    }

                }catch (Exception e){
                    antesTITS = 0;
                }
                if (caracter.equals("\n") && fila==1){
                    posTITS=posicion;
                }
                try {
                    if (niveles.substring(posicion+1,posicion+2).equals("-")){
                        postMapa = posicion;
                    }

                }catch (Exception e){
                    postMapa = niveles.length()-1;
                }

            }

        }
        int antMapa = posTITS+1;
        String titulo = niveles.substring(antesTITS,posTITS);
        String mapa = niveles.substring(antMapa,postMapa);
        return new Nivel(titulo,mapa,n);
    }

    public static int getTotalNiveles() {
        String niveles = Const.NIVELES;
        int numNiveles = 1;
        for (int posicion = 0; posicion < niveles.length(); posicion++) {
            String caracter = niveles.substring(posicion,posicion+1);
            if (caracter.equals("-")){
                numNiveles++;
                posicion = posicion+2;
            }

        }


        return numNiveles;
    }
}
