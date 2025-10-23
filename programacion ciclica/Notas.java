/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese cuantas notas desea registrar para calcular su promedio:");
        int Nnotas = scanner.nextInt();
        int counter = 1;
        double suma = 0;
        double nota = 0;
        double promedio;

        do {
            System.out.println("Ingrese la nota: " + counter );
            nota = scanner.nextDouble();

            if (nota > 0 && nota <= 5) {
                suma += nota;
                counter++;
            } else {
                System.out.println("Nota inválida. Debe estar entre 1 y 5.");
            }

        } while (counter <= Nnotas);

        promedio = suma / Nnotas;
        System.out.println("\nEl promedio de sus " + Nnotas + " notas es: " + promedio);

        scanner.close();
    }
}