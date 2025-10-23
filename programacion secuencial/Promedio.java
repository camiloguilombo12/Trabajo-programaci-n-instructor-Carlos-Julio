import java.util.Scanner;

public class Promedio {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("ingrese la primer nota:");
        double nota1 = scanner.nextDouble();
        
        System.out.println("ingrese la segunda nota:");
        double nota2 = scanner.nextDouble();
        
        System.out.println("ingrese la tercer nota:");
        double nota3 = scanner.nextDouble();
        
        double Promedio = (nota1 + nota2 + nota3)/3;
        System.out.println("el promedio de las 3 notas es:" + Promedio);
    }
}
