package javaapplication35;

import conexion.Conexion;
import java.util.Scanner;

public class JavaApplication35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conexion con = new Conexion();

        System.out.println("Bienvenido al sistema universitario");
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        con.insertarEstudiante(nombre);

        System.out.println("\nEstudiantes registrados:");
        con.mostrarEstudiantes();

        // Crear una materia simple con NRC
        con.insertarMateria("Base de Datos", "NRC123");

        System.out.println("\nNRC disponibles:");
        con.mostrarNRCs();

        // Inscribir estudiante en NRC
        System.out.print("\nIngrese ID estudiante para inscribir: ");
        int idEst = sc.nextInt();
        System.out.print("Ingrese ID NRC a inscribir: ");
        int idNRC = sc.nextInt();
        con.inscribirEstudiante(idEst, idNRC);

        System.out.println("\nInscripciones actuales:");
        con.mostrarInscripciones();
    }
}