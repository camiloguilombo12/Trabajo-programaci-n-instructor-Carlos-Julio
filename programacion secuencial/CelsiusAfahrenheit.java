import java.util.Scanner;

public class CelsiusAfahrenheit {

    public static void main(String[] args) {
        Scanner sacaner = new Scanner(System.in);
        System.out.println("ingrese la temperatura en celsius:");

        double celsius = sacaner.nextDouble();

        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("La temperatura en fahrenheit es: " + fahrenheit);

        sacaner.close();


    }
}