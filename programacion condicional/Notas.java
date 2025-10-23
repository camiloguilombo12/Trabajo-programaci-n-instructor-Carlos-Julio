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

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.println("ingresar la nota final del estudiente:");
        double notaFinal = scanner.nextDouble();
        
        int categoria;
        if(notaFinal > 4.5 && notaFinal < 5){
            categoria= 1;
        }else if(notaFinal >= 3 && notaFinal < 4.5){
            categoria= 2;
        }else {
            categoria= 3;
        }
        
        switch(categoria){
            case 1:
                System.out.println("Tu nota es EXCELENTE");
                break;
            case 2:
                System.out.println("Tu nota es BUENA");
                break;
            case 3:
                System.out.println("Tu nota es INSUFICIENTE");
                break;
            default:
                System.out.println("NO PUEDO DETERMINAR LA CATEGORIA DE TU NOTA!");
        }
        scanner.close();
        
    }
}
