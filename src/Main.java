import java.util.ArrayList;
import java.util.List;

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Laptop", 799.99));
        productos.add(new Producto("Mouse", 29.99));
        productos.add(new Producto("Teclado", 89.99));

        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }
}

