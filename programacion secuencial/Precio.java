import java.util.Scanner;

public class Precio {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el precio del producto:");

        double precio = scanner.nextDouble();
        double IVA = precio * 0.19;

        double valorConIVA = precio + IVA;
        System.out.println("El valor del producto con IVA es: " + valorConIVA);

        scanner.close();
    }

}