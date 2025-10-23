import java.util.Scanner;


public class CuentaBancaria {
    private String titular;
    private float saldo;
    
    public CuentaBancaria(String titular, float saldo){
        this.titular=titular;
        this.saldo= saldo;
        
    }
    public void setTitular(String titular){
        this.titular= titular;
    }
    
    public String getTitular(){
        return titular;
    }
    
    public void setSaldo(float saldo){
        this.saldo= saldo;
    }
    
    public float getSaldo(){
        return saldo;
    }
    
    public void depositar(float dineroDep){
        this.saldo= saldo+dineroDep;
        System.out.println("Senor(a) " +getTitular() +" ha depositado $"+dineroDep);
    }
    
    public void retirar(float dineroRet){
        if(dineroRet<=this.saldo){
            this.saldo= saldo-dineroRet;
            System.out.println("Senor(a) " +getTitular() +" ha retirado $"+dineroRet);
        }else{
            System.out.println("Saldo insuficiente");
        }
    }   
    
    public void mostrarSaldo(){
        System.out.println("Saldo actual: $"+getSaldo());
    }
    public void menu(){
        System.out.println("Elija la accion que desea hacer:");
        System.out.println("Digite 1 para hacer un deposito ");
        System.out.println("Digite 2 para hacer un retiro");
        System.out.println("Digite 3 para consultar saldo");
        System.out.println("Digite 0 para cerrar Programa");
        }
    
    public static void main(String args[]) {
        
        
        Scanner sc= new Scanner(System.in);
        
        System.out.println("Ingrese el nombre del titular: ");
        String titular= sc.nextLine();
        
        CuentaBancaria cuenta1=new CuentaBancaria(titular, 2000000);
        
        cuenta1.menu();
        int opcion=sc.nextInt();
        
        
        while(opcion>=0 && opcion<=3){
        if (opcion == 1) {
            System.out.println("Ingrese el dinero que desea depositar: $");
            float dineroDep= sc.nextFloat();
            cuenta1.depositar(dineroDep); 
            
        } else if(opcion==2){
            System.out.println("Ingrese el dinero que desea retirar: $");
            float dineroRet=sc.nextFloat();
            cuenta1.retirar(dineroRet);
        }else if(opcion==3){
            cuenta1.mostrarSaldo();
        } else if(opcion==0){
            System.out.println("El programa ha finalizado...");
            break;
            
            }
        
        cuenta1.menu();
        opcion=sc.nextInt();
        }
        sc.close();
    }
}



