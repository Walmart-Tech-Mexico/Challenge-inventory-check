import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WarehouseUtils {
    public static void compareInventory(Warehouse referenceWarehouse, Warehouse otherWarehouse) {
        System.out.println("Comparando " + referenceWarehouse.getName() + " con " + otherWarehouse.getName() + ":");

        // 1. Iterar sobre los productos del primer almacén (this.productos)
        for (Product productInReferenceWarehouse : referenceWarehouse.getProducts()) {
            // 2. Para cada producto, buscar si existe en el otro almacén
            // (otroAlmacen.productos)
            boolean productFound = false;

            for (Product productInOtherWarehouse : otherWarehouse.getProducts()) {
                // 3. Si el producto existe en ambos almacenes, comparar el stock
                if (productInReferenceWarehouse.equals(productInOtherWarehouse)) {
                    productFound = true;
                    // 4. Si el stock es diferente, imprimir un mensaje indicando la diferencia
                    if (productInReferenceWarehouse.getStock() != productInOtherWarehouse.getStock()) {
                        System.out
                                .println("Producto " + productInReferenceWarehouse.getName()
                                        + " tiene diferente stock:");
                        System.out.println("  - " + referenceWarehouse.getName() + ": "
                                + productInReferenceWarehouse.getStock() + " unidades");
                        System.out.println(
                                "  - " + otherWarehouse.getName() + ": " + productInOtherWarehouse.getStock()
                                        + " unidades");
                        System.out.println("  → Diferencia: " +
                                Math.abs(productInReferenceWarehouse.getStock() - productInOtherWarehouse.getStock())
                                + " unidades");
                    }
                    break;
                }
            }
            // 5. Si el producto no existe en el otro almacén, imprimir un mensaje indicando
            // que no se encuentra
            if (!productFound) {
                System.out.println("Producto " + productInReferenceWarehouse.getName() + " ("
                        + productInReferenceWarehouse.getCode() + ") está en "
                        + referenceWarehouse.getName() + " pero no en " + otherWarehouse.getName());
            }
        }

        // 6. Repetir el proceso para los productos que están en el otro almacén pero no
        // en el primero
        for (Product productInOtherWarehouse : otherWarehouse.getProducts()) {
            boolean productFound = false;

            for (Product productInReferenceWarehouse : referenceWarehouse.getProducts()) {
                if (productInOtherWarehouse.equals(productInReferenceWarehouse)) {
                    productFound = true;
                    break;
                }
            }
            if (!productFound) {
                System.out.println("Producto " + productInOtherWarehouse.getName() + " ("
                        + productInOtherWarehouse.getCode() + ") está en "
                        + otherWarehouse.getName() + " pero no en " + referenceWarehouse.getName());
            }
        }
    }

    public static void compareInventoryUsingMaps(Warehouse referenceWarehouse, Warehouse otherWarehouse) {
        System.out.println(
                "Comparando (usando Maps) " + referenceWarehouse.getName() + " con " + otherWarehouse.getName() + ":");

        // Mapear productos del otro almacén por código para búsqueda rápida
        Map<String, Product> productsFromOtherWarehouse = new HashMap<>();

        for (Product productInOtherWarehouse : otherWarehouse.getProducts()) {
            productsFromOtherWarehouse.put(productInOtherWarehouse.getCode(), productInOtherWarehouse);
        }

        for (Product productInReferenceWarehouse : referenceWarehouse.getProducts()) {
            Product productInOtherWarehouse = productsFromOtherWarehouse.get(productInReferenceWarehouse.getCode());

            if (productInOtherWarehouse == null) {
                System.out.println("Producto " + productInReferenceWarehouse.getName() + " (código "
                        + productInReferenceWarehouse.getCode() + ") está en "
                        + referenceWarehouse.getName() + " pero no en " + otherWarehouse.getName());
                continue;
            }

            if (productInReferenceWarehouse.getStock() != productInOtherWarehouse.getStock()) {
                System.out.println("Diferencia en stock para el producto " + productInReferenceWarehouse.getName()
                        + " (código "
                        + productInReferenceWarehouse.getCode() + "):");
                System.out.println("  - " + referenceWarehouse.getName() + ": "
                        + productInReferenceWarehouse.getStock() + " unidades");
                System.out.println("  - " + otherWarehouse.getName() + ": " + productInOtherWarehouse.getStock()
                        + " unidades");
                System.out.println("  → Diferencia: " +
                        Math.abs(productInReferenceWarehouse.getStock() - productInOtherWarehouse.getStock())
                        + " unidades");
            }
        }

        Set<String> productCodesFromReferenceWarehouse = new HashSet<>();

        for (Product productInReferenceWarehouse : referenceWarehouse.getProducts()) {
            productCodesFromReferenceWarehouse.add(productInReferenceWarehouse.getCode());
        }

        for (Product productInOtherWarehouse : otherWarehouse.getProducts()) {
            if (!productCodesFromReferenceWarehouse.contains(productInOtherWarehouse.getCode())) {
                System.out.println("Producto " + productInOtherWarehouse.getName() + " (código "
                        + productInOtherWarehouse.getCode() + ") está en "
                        + otherWarehouse.getName() + " pero no en " + referenceWarehouse.getName());
            }
        }
    }
}