package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Triage triage = new Triage();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nSistema de Triage - Menú");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Ver siguiente paciente");
            System.out.println("3. Atender paciente");
            System.out.println("4. Mostrar contadores");
            System.out.println("5. Deshacer última atención");
            System.out.println("6. Mostrar reporte");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir nueva línea

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del paciente: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese la prioridad (1: Rojo, 2: Amarillo, 3: Verde): ");
                    int prioridad = scanner.nextInt();
                    triage.registrarPaciente(nombre, prioridad);
                    break;
                case 2:
                    Paciente siguiente = triage.verSiguiente();
                    System.out.println("Siguiente paciente: " + (siguiente != null ? siguiente : "Ninguno"));
                    break;
                case 3:
                    Paciente atendido = triage.atender();
                    System.out.println("Paciente atendido: " + (atendido != null ? atendido : "Ninguno"));
                    break;
                case 4:
                    triage.mostrarContadores();
                    break;
                case 5:
                    triage.deshacerAtencion();
                    System.out.println("Última atención deshecha.");
                    break;
                case 6:
                    triage.reporte();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}