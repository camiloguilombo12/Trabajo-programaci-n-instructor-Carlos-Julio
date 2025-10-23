/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Tablas {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        
        Scanner scanner = new Scanner(System.in);  
        System.out.println("ingresa el numero del cual quieres la tabla de multiplicar:");
        int numero = scanner.nextInt();
        
        for(int i=1; i<=10; i++){
            int multiplicacion = numero * i;
            
            System.out.println(numero  + "x" + i + "=" + multiplicacion);
            
        }
    }
}
