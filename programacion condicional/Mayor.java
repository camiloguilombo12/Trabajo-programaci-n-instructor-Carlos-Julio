/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Mayor {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingrese el segundo numero: ");
        int num2 = scanner.nextInt();
        
        System.out.print("Ingrese el tercer numero: ");
        int num3 = scanner.nextInt();
        
        int mayor;

        if (num1 > num2 && num1 > num3) {
            mayor = num1;
        } else if (num2 > num1 && num2 > num3) {
            mayor = num2;
        } else if (num3 > num1 && num3 > num2) {
            mayor = num3;
        } else {
            System.out.println("Hay hay un unico numero mayor");
            return;
        }

        System.out.println("El numero mayor es: " + mayor);
    }
}