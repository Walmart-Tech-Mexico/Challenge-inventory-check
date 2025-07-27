import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
	public static void main(String[] args) {
		// Tu código comienza aquí
		System.out.println("Reto: Comparación de inventario entre almacenes");

		// Crear productos de ejemplo
		Producto producto1 = new Producto("001", "Camiseta", "Ropa", 25.0, 50);
		Producto producto2 = new Producto("002", "Pantalón", "Ropa", 45.0, 30);
		Producto producto3 = new Producto("003", "Zapatos", "Calzado", 80.0, 20);
		Producto producto4 = new Producto("004", "Gorra", "Accesorios", 15.0, 100);
		Producto producto5 = new Producto("005", "Sudadera", "Ropa", 60.0, 15);
		Producto producto6 = new Producto("006", "Calcetines", "Ropa", 10.0, 200);
		Producto producto7 = new Producto("007", "Chaqueta", "Ropa", 70.0, 12);
		Producto producto8 = new Producto("008", "Cinturón", "Accesorios", 20.0, 50);
		Producto producto9 = new Producto("009", "Bolso", "Accesorios", 55.0, 8);
		Producto producto10 = new Producto("010", "Sombrero", "Accesorios", 35.0, 25);

		// Crear almacén 1 y agregar productos
		Almacen almacen1 = new Almacen("Almacén Norte");
		almacen1.agregarProducto(producto1);
		almacen1.agregarProducto(producto2);
		almacen1.agregarProducto(producto3);
		almacen1.agregarProducto(producto5);
		almacen1.agregarProducto(producto6);
		almacen1.agregarProducto(producto7);
		almacen1.agregarProducto(producto8);
		almacen1.agregarProducto(producto10);

		// Crear almacén 2 y agregar productos (con algunas diferencias)
		Almacen almacen2 = new Almacen("Almacén Sur");
		almacen2.agregarProducto(producto1);
		almacen2.agregarProducto(new Producto("002", "Pantalón", "Ropa", 45.0, 20)); // Diferente stock
		almacen2.agregarProducto(producto4); // Producto diferente
		almacen2.agregarProducto(producto5);
		almacen2.agregarProducto(producto6);
		almacen2.agregarProducto(new Producto("007", "Chaqueta", "Ropa", 70.0, 1));// Difetnecia de stock
		almacen2.agregarProducto(producto8);
		almacen2.agregarProducto(producto9);

		// Comparar los almacenes
		System.out.println("\nComparación de inventario:");
		 almacen1.compararInventario(almacen2);
		 
		System.out.println("-----------------------------------------------");
		
		System.out.println("Metodo con Map");
		almacen1.compararInventarioMap(almacen2);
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
	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCategoria() {
		return categoria;
	}

	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}

	// Setters
	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "Producto{" + "codigo='" + codigo + '\'' + ", nombre='" + nombre + '\'' + ", categoria='" + categoria
				+ '\'' + ", precio=" + precio + ", stock=" + stock + '}';
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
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

	// TODO: Implementar la lógica para comparar los inventarios de los dos
	// almacenes
	// 1. Iterar sobre los productos del primer almacén (this.productos)
	// 2. Para cada producto, buscar si existe en el otro almacén
	// (otroAlmacen.productos)
	// 3. Si el producto existe en ambos almacenes, comparar el stock
	// 4. Si el stock es diferente, imprimir un mensaje indicando la diferencia
	// 5. Si el producto no existe en el otro almacén, imprimir un mensaje indicando
	// que no se encuentra
	// 6. Repetir el proceso para los productos que están en el otro almacén pero no
	// en el primero

	public void compararInventario(Almacen otroAlmacen) {
		
		System.out.println("Comparando " + this.nombre + " con " + otroAlmacen.nombre + ":");
		
		
		//Creamos un flujo que nos permite aplicar operaciones intermedias y poder trabajar con programación funcional.
		this.productos.stream()
				//Comenzamos la Iteración de cada producto de this.productos 
										//Dentro del lambda usaremos otro flujo para buscar coincidencias
				.forEach(productoAn -> {otroAlmacen.productos
					.stream()
					//Dentro de el flujo (de otroAlmacen) filtramos por codigo
					.filter(productoAs -> productoAs.equals(productoAn))
					//Tomamos la primer coincidencia
					.findFirst()
					//IfPOE Primer parámetro si hay coincidencia comparamos por stock
					.ifPresentOrElse(pE -> {
								
						//comparamamos sus stocks 
						if (productoAn.getStock() != pE.getStock()) {
							int dif = productoAn.getStock() - pE.getStock();
							
						
							System.out.printf("%nEn el %s el producto %s tiene un stock: %d%n"
										+ "En el %s el mismo producto tiene un stock de: %d%n"
										+ "La diferencia es de: %d %n%n",
										this.nombre, productoAn.getNombre(), productoAn.getStock(), otroAlmacen.nombre,
										pE.getStock(), dif);
							//IfPOE segundo parámetro si no hay coincidencia 
						}}, () -> {
							
					
							System.out.printf("El producto: %s%nSolo se encuentra en el: %s%n", productoAn.getNombre(),
								this.nombre);
						   });

		});
		
		//segunda iteración verificamos productos que están en el almacén sur pero no en el norte.
		otroAlmacen.productos.
		stream()
		.forEach(productoAs -> {
			
			boolean noExisteN = this.productos.
								stream().
								noneMatch(productoAn -> productoAn.equals(productoAs));

			if (noExisteN) {

				System.out.println();
				System.out.printf("El producto: %s%nSolo se encuentra en el: %s%n", productoAs.getNombre(),
						otroAlmacen.nombre);
			}
		});
		
	}

	public void compararInventarioMap(Almacen otroAlmacen) {
		//Método optimizado para comparar inventarios entre dos almacenes
		//Utiliza un Map para reducir la complejidad
		//Evitamos el uso de bucles anidados y haciendo el proceso más eficiente
		
		//Convertimos la lista a un Map del Almacén 
		//K = código del producto | V = objeto Producto
		Map<String, Producto> productosAn = this.productos.stream()
				.collect(Collectors.toMap(Producto::getCodigo, p -> p));
		
		//Iteramos sobre los productos del segundo Almacén
		for (Producto productoAs : otroAlmacen.productos) {

			//Obtenemos el producto del Almacén norte que coincide con el del sur
			Producto productoAn = productosAn.get(productoAs.getCodigo());
			
			//Si exite en norte y es igual al de sur
			if (productoAn != null && productoAn.equals(productoAs)) {
				
				//Eliminamos el producto que hemos procesado, los únicos que quedarán serán los que se encuentran en el almacén norte
				productosAn.remove(productoAs.getCodigo());

				//Verificamos si sus stocks son diferente
				if (productoAn.getStock() != productoAs.getStock()) {

					int dif = productoAn.getStock() - productoAs.getStock();
					

					System.out.printf("El producto %s en el %s tiene un stock de: %d%n"
							+ "El mismo producto en el %s tiene un stock de: %d%n" + "La diferencia es de %d%n%n",
							productoAn.getNombre(), this.nombre, productoAn.getStock(), otroAlmacen.nombre,
							productoAs.getStock(), dif);

				}

			} else {
				//Si el producto no existe en el primer almacén, mostramos el producto exclusivo del almacén sur
				System.out.printf("El producto: %s%nSolo se encuentra disponible en el %s%n%n", productoAs.getNombre(),
						otroAlmacen.nombre);
			}
		}
		
		//Iteramos nuevamente los productos que aún se encuentran en el Map que son los exclusivos del AN
		for (Producto p : productosAn.values()) {
			System.out.printf("El producto: %s%nSolo se encuentra en el %s%n%n", p.getNombre(), this.nombre);
		}
	}
	
}
