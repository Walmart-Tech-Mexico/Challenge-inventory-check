import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class Main {
    public static void main(String[] args) {
        // Tu código comienza aquí
        System.out.println("Reto: Comparación de inventario entre almacenes");

        // Crear productos de ejemplo
        Producto producto1 = new Producto("001", "Camiseta", "Ropa", 25.0, 50);
        Producto producto2 = new Producto("002", "Pantalón", "Ropa", 45.0, 30);
        Producto producto3 = new Producto("003", "Zapatos", "Calzado", 80.0, 20);
        Producto producto4 = new Producto("004", "Gorra", "Accesorios", 15.0, 100);

        // Crear almacén 1 y agregar productos
        Almacen almacen1 = new Almacen("Almacén Norte");
        almacen1.agregarProducto(producto1);
        almacen1.agregarProducto(producto2);
        almacen1.agregarProducto(producto3);

        // Crear almacén 2 y agregar productos (con algunas diferencias)
        Almacen almacen2 = new Almacen("Almacén Sur");
        almacen2.agregarProducto(producto1);
        almacen2.agregarProducto(new Producto("002", "Pantalón", "Ropa", 45.0, 20)); // Diferente stock
        almacen2.agregarProducto(producto4); // Producto diferente

        // Comparar los almacenes
        System.out.println("\nComparación de inventario:");
        compararInventarios(almacen1, almacen2);
    }

    public static void compararInventarios(Almacen almacen1,Almacen almacen2) {
        almacen1.compararInventario(almacen2);
        almacen2.compararInventario(almacen1);
    }
}

class Producto {
    private String codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, String categoria, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    // Setters
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Producto{" +
               "codigo='" + codigo + '\'' +
               ", nombre='" + nombre + '\'' +
               ", categoria='" + categoria + '\'' +
               ", precio=" + precio +
               ", stock=" + stock +
               '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto producto = (Producto) obj;
        return codigo.equals(producto.codigo);
    }
}



class Almacen {
    private String nombre;
    private List<Producto> productos;

    public Almacen(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // TODO: Implementar la lógica para comparar los inventarios de los dos almacenes
    // 1. Iterar sobre los productos del primer almacén (this.productos)
    // 2. Para cada producto, buscar si existe en el otro almacén (otroAlmacen.productos)
    // 3. Si el producto existe en ambos almacenes, comparar el stock
    // 4. Si el stock es diferente, imprimir un mensaje indicando la diferencia
    // 5. Si el producto no existe en el otro almacén, imprimir un mensaje indicando que no se encuentra
    // 6. Repetir el proceso para los productos que están en el otro almacén pero no en el primero
    public void compararInventario(Almacen otroAlmacen) {
        System.out.println("\n\nComparando " + this.nombre + " con " + otroAlmacen.nombre + ":");
        this.productos.forEach(producto -> {
            Optional<Producto> searchProduct =otroAlmacen.productos.stream().filter(p->p.getCodigo().equals(producto.getCodigo())).findFirst();
            if(searchProduct.isPresent()) {
                System.out.println(
                        String.format("Producto: %s%n Stock en almacen %s: %s%n Stock en almacen%s: %s",
                                producto.getNombre(),this.nombre,producto.getStock(),otroAlmacen.nombre,searchProduct.get().getStock()));
            }else{
                System.out.println(String.format("El  %s no se encuentra en el almacen %s",producto,otroAlmacen.nombre));
            }
        });
    }
}