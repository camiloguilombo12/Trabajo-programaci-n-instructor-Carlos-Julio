/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class MaxMin {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        
        System.out.println("ingrese 10 numeros: ");
        for(int i=0; i < 10; i++){
            System.out.println("numero " +(i+1) + ": ");
            numeros[i]=scanner.nextInt();
        }
        
       int mayor= numeros[0];
       int menor= numeros[0];
       
       
      for (int i = 1; i < 10; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("\nEl numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);

        scanner.close();
    }
}