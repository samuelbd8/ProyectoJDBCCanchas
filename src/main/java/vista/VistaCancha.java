/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author samue
 */

import java.util.Scanner;

public class VistaCancha {

    private Scanner scanner;

    public VistaCancha() {

        scanner = new Scanner(System.in);
    }

    public int mostrarMenu() {

        System.out.println("\n====== MENÚ ======");

        System.out.println("1. Registrar cancha");
        System.out.println("2. Listar canchas");
        System.out.println("3. Actualizar cancha");
        System.out.println("4. Eliminar cancha");
        System.out.println("5. Salir");

        System.out.print("Seleccione una opción: ");

        return Integer.parseInt(scanner.nextLine());
    }

    public String pedirNombre() {

        System.out.print("Ingrese nombre: ");

        return scanner.nextLine();
    }

    public String pedirDeporte() {

        System.out.print("Ingrese deporte: ");

        return scanner.nextLine();
    }

    public int pedirCapacidad() {

        System.out.print("Ingrese capacidad: ");

        return Integer.parseInt(scanner.nextLine());
    }

    public int pedirId() {

        System.out.print("Ingrese ID: ");

        return Integer.parseInt(scanner.nextLine());
    }

    public void mostrarMensaje(String mensaje) {

        System.out.println(mensaje);
    }
}
