/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Suma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5]; 
        int suma = 0;

        System.out.println("Ingrese 5 numeros:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            suma += numeros[i]; 
        }

        System.out.println("\nLa suma total de los 5 numeros es: " + suma);

        scanner.close();
    }
}
