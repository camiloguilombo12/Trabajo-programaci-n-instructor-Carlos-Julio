import java.util.Scanner;

public class Person {
    private String nombre;
    private int edad;
    
    public Person(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    
    public void establecerNombre(String nombre){
        this.nombre = nombre;                
    }
    
    public String obtenerNombre(){
        return nombre;
    }
    
    public void establecerEdad(int edad){
        this.edad = edad;                
    }
    
    public int obtenerEdad(){
        return edad;
    }
   
    public void verificarEdad(){
       if(this.obtenerEdad() >= 18){
           System.out.println(this.obtenerNombre() + " eres mayor de edad");
       } else {
           System.out.println(this.obtenerNombre() + " eres menor de edad");
       }
   }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        Person persona = new Person(nombre, edad);
        persona.verificarEdad();
        
        scanner.close();
    }
}