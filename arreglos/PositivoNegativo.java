/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class PositivoNegativo {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
     Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        int positivos=0;
        int negativos=0;
        
        System.out.println("ingrese 10 numeros: ");
        for(int i=0; i < 10; i++){
            System.out.println("numero " +(i+1) + ": ");
            numeros[i]=scanner.nextInt();
        }
       
        System.out.println("numeros positivos: ");
      for (int i = 0; i < 10; i++) {
            if (numeros[i] > 0) {
                System.out.println(numeros[i]);
                positivos++;
            }
      }
        System.out.println("numeros negativos: ");
      for (int i = 0; i < 10; i++) {
            if (numeros[i] < 0) {
                System.out.println(numeros[i]);
                negativos++;
            }
      }
            
        System.out.println("la cantidad de numeros positivos es: " + positivos);
        
        System.out.println("la cantidad de numeros negativos es: " + negativos);

        scanner.close();
        }
      
    }
