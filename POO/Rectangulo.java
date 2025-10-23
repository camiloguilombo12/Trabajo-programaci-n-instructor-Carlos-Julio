import java.util.Scanner;

public class Rectangulo {
    private float base;
    private float altura;

    public Rectangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public float getBase() {
        return base;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getAltura() {
        return altura;
    }
    private float area() {
        return base * altura;
    }
    private float perimetro() {
        return 2 * (base + altura);
    }

    public void mostrarArea() {
        if (base > 0 && altura > 0) {
            System.out.println("El area del rectangulo es: " + area());
        } else {
            System.out.println("ERROR: Ingresa un valor valido...");
        }
    }

    public void mostrarPerimetro() {
        if (base > 0 && altura > 0) {
            System.out.println("El perimetro del rectangulo es: " + perimetro());
        } else {
            System.out.println("ERROR: Ingresa un valor valido...");
        }
    }

    public void mostrarMenu() {
        System.out.println();
        System.out.println("Ingresa la opcion a calcular:");
        System.out.println("Digite 1 para calcular el area,");
        System.out.println("Digite 2 para calcular el perimetro,");
        System.out.println("Digite 0 para cerrar el Programa");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("SISTEMA PARA CALCULAR AREA O PERIMETRO DE UN RECTANGULO.");
        System.out.print("Ingresa la base del rectangulo: ");
        float base = sc.nextFloat();
        System.out.print("Ingresa la altura del rectangulo: ");
        float altura = sc.nextFloat();

        Rectangulo rectangulo = new Rectangulo(base, altura);

        rectangulo.mostrarMenu();
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                rectangulo.mostrarArea();
                break;
            case 2:
                rectangulo.mostrarPerimetro();
                break;
            case 0:
                System.out.println("EL PROGRAMA HA FINALIZADO...");
                break;
            default:
                System.out.println("Ingresaste un valor invalido");
        }

        sc.close();
    }
}