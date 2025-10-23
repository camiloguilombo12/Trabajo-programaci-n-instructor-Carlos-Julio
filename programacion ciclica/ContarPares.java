/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author JUAN CAMILO
 */
public class ContarPares {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        int numeros =1;
        int counterPar = 0;
        
        while(numeros >= 1 && numeros < 50){
            numeros++;
            
            if(numeros %2==0){
                counterPar++;
            }
            
        }
        
        System.out.println("la cantidad de numeros pares entre el 1 y el 50 es de: " + counterPar);
    }
}
