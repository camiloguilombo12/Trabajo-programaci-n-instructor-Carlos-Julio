/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Pago {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingrese la cantidad a pagar, si el monto es mayor a 100.000 se le ara un descuento de el 10%");
        double pago = scanner.nextDouble();
        
        if(pago > 100000){
        double descuento = pago * 0.1;
        double totalDescuento = pago - descuento;
            System.out.println("el total a pagar con su descuento realizadon es de:" + totalDescuento);
        }else{
            System.out.println("No se le realizo descuento por que su monto es menor a 100000");
        }
    }
}
