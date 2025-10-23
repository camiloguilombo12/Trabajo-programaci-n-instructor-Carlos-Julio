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

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        double suma = 0;
        
        System.out.println("ingresar el valor n:");
        byte n = scanner.nextByte();
        
        for(int i=1; i<=n; i++){
        suma = suma + i;
        }
        System.out.println("La suma de los primeros " + n + " numeros naturales es: " + suma);
    }
}
