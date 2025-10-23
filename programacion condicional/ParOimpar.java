/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class ParOimpar {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingrese un numero:");
        int numero = scanner.nextInt();
        
        if(numero %2 == 0){
            System.out.println("el numero es par"); 
        }else{
            System.out.println("el numero es impar");
        }
        
    }
}
