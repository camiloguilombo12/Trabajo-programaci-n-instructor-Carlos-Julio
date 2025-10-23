import java.util.Scanner;

public class Estudiante {
    private String nombre;
    private float[] notas;
    private float promedio;
    
    public Estudiante(String nombre, float[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }
    
    public void calcularPromedio() {
        float suma = 0;
        for(float nota : notas) {
            suma += nota;
        }
        promedio = suma / notas.length;
        
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio: " + promedio);
        System.out.println(promedio >= 3 ? "APROBADO!" : "REPROBADO!");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] notas = new float[5];
        
        System.out.print("Nombre del estudiante: ");
        String nombre = sc.nextLine();
        
        for(int i = 0; i < 5; i++) {
            System.out.print("Nota " + (i+1) + ": ");
            float nota = sc.nextFloat();
            
            if(nota > 5 || nota <= 0) {
                System.out.println("Nota inválida");
                return;
            }
            notas[i] = nota;
        }
        
        new Estudiante(nombre, notas).calcularPromedio();
        sc.close();
    }
}



