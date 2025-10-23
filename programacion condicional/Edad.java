/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Edad {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingrese la edad:");
        int edad = scanner.nextInt();
        
        if (edad >= 18){
            System.out.println("es mayor de edad");
        }else{
            System.out.println("es menor de edad");
        }
        
    }
}
