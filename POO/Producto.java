import java.util.Scanner;

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;
    
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return precio * cantidad;
    }
    
    public void aplicarDescuento(double porcentaje) {
        if(porcentaje > 0 && porcentaje <= 100) {
            double descuento = calcularTotal() * (porcentaje / 100);
            double precioFinal = calcularTotal() - descuento;
            System.out.println("Precio original: $" + calcularTotal());
            System.out.println("Descuento aplicado: " + porcentaje + "%");
            System.out.println("Precio final: $" + precioFinal);
        } else {
            System.out.println("Porcentaje de descuento inválido");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese nombre del producto: ");
        String nombre = sc.nextLine();
        
        System.out.print("Ingrese precio unitario: $");
        double precio = sc.nextDouble();
        
        System.out.print("Ingrese cantidad: ");
        int cantidad = sc.nextInt();
        
        Producto producto = new Producto(nombre, precio, cantidad);
        
        System.out.print("Ingrese porcentaje de descuento: ");
        double descuento = sc.nextDouble();
        
        producto.aplicarDescuento(descuento);
        
        sc.close();
    }
}