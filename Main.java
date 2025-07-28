public class Main {
    public static void main(String[] args) {
        // Tu código comienza aquí
        System.out.println("Reto: Comparación de inventario entre almacenes");

        // Crear productos de ejemplo
        Product tShirt = new Product("001", "Camiseta", "Ropa", 25.0, 50);
        Product pants = new Product("002", "Pantalón", "Ropa", 45.0, 30);
        Product shoes = new Product("003", "Zapatos", "Calzado", 80.0, 20);
        Product cap = new Product("004", "Gorra", "Accesorios", 15.0, 100);

        // Crear almacén 1 y agregar productos
        Warehouse northWarehouse = new Warehouse("Almacén Norte");
        northWarehouse.addProduct(tShirt);
        northWarehouse.addProduct(pants);
        northWarehouse.addProduct(shoes);

        // Crear almacén 2 y agregar productos (con algunas diferencias)
        Warehouse southWarehouse = new Warehouse("Almacén Sur");
        southWarehouse.addProduct(tShirt);
        southWarehouse.addProduct(new Product("002", "Pantalón", "Ropa", 45.0, 20)); // Diferente stock
        southWarehouse.addProduct(cap); // Producto diferente

        // Comparar los almacenes
        System.out.println("\nComparación de inventario:");
        WarehouseUtils.compareInventory(northWarehouse, southWarehouse);

        System.out.println();
        WarehouseUtils.compareInventoryUsingMaps(northWarehouse, southWarehouse);
    }
}