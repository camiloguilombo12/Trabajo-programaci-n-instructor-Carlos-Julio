/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author JUAN CAMILO
 */
public class Invertir {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        byte [] numeros= new byte[10];
        numeros[0]=5;
        numeros[1]=-6;
        numeros[2]=45;
        numeros[3]=-9;
        numeros[4]=7;
        numeros[5]=-14;
        numeros[6]=-6;
        numeros[7]=-12;
        numeros[8]=25;
        numeros[9]=13;
        
        byte num = 0;
        
        for(int i=numeros.length-1; i>=0; i--){
            num= numeros[i];
            System.out.println(+num);
            
        }
    }
}
