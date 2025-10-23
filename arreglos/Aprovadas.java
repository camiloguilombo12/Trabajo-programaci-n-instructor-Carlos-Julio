/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author JUAN CAMILO
 */
public class Aprovadas {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ingresa la cantidad de notas que deseas registrar.");
        int Nnotas= sc.nextInt();
        
        
        float [] notas= new float[Nnotas];
        float nota=0;
        
        for(int i=0; i<notas.length; i++){
            System.out.println("Ingrese su "+(i+1)+" nota:");
            nota= sc.nextFloat();
            
            if(nota>=3 && nota<=5){
                System.out.println("Tu nota "+nota +" es APROBADA");
            } else {
                System.out.println("Tu nota "+nota +" es DESAPROBADA");
            }
            
            if(nota<0 ^ nota>5){
                System.out.println("La nota ingresada es invalida");
                break;
            }
            
 
        }
        
       
    }
}
