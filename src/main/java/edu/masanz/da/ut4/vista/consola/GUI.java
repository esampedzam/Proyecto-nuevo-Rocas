package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.modelo.Personaje;

import java.util.Scanner;

public class GUI {
//TODOS LOS METODOS SON ESTATICOS
    private static Scanner teclado = new Scanner(System.in);


    public static final String separador = "-------------------------------------";
    public static void mostrarTitulo() {
        System.out.println("PROYECTO_UT4");
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles : ");
        System.out.println("W . Mover arriba");
        System.out.println("A. Mover izquierda");
        System.out.println("S. Mover abajo");
        System.out.println("D. Mover derecha");
        System.out.println("D. Mover derecha");
        System.out.println("0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("["+ simbolo +"]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.print(mensaje);
    }

    public static String pedirAccion() {
        System.out.print("Introduce una accion : ");
        String accion = teclado.nextLine();
        if (accion.isEmpty()){
            return "0";
        }

        return accion.toUpperCase() ;
    }
}
