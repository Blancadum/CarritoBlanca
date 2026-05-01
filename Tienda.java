import java.util.ArrayList;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PASO 3: Clase Tienda
 *
 * Gestiona el inventario y procesa compras
 */
public class Tienda {

    // PASO 3.1: Atributos
    // TODO: private ArrayList<Producto> productos;
    // TODO: private Carrito carrito;

    // PASO 3.2: Constructor
    // PISTA: inicializa ArrayList y crea Carrito
    // TODO: public Tienda() {
    // TODO:     productos = new ArrayList<>();
    // TODO:     carrito = new Carrito();
    // TODO: }

    // PASO 3.3: Método cargarInventario
    // PISTA: crea 5 productos de ejemplo
    // PISTA: usa: new Producto(id, nombre, precio, stock)
    // PISTA: agrega a ArrayList con .add()
    // TODO: public void cargarInventario() {
    // TODO:     productos.add(new Producto(1, "Laptop", 899.99, 5));
    // TODO:     productos.add(new Producto(2, "Mouse", 29.99, 20));
    // TODO:     productos.add(new Producto(3, "Teclado", 79.99, 15));
    // TODO:     productos.add(new Producto(4, "Monitor", 299.99, 8));
    // TODO:     productos.add(new Producto(5, "Auriculares", 149.99, 12));
    // TODO:     System.out.println("✅ Inventario cargado");
    // TODO: }

    // PASO 3.4: Método mostrarCatalogo
    // PISTA: imprime "=== CATÁLOGO ===" y cada producto con getInfo()
    // TODO: public void mostrarCatalogo() {
    // TODO:     System.out.println("=== CATÁLOGO ===");
    // TODO:     for (Producto p : productos) {
    // TODO:         System.out.println(p.getInfo());
    // TODO:     }
    // TODO: }

    // PASO 3.5: Método buscarProducto
    // PISTA: recibe nombre (String)
    // PISTA: recorre productos buscando coincidencia (nombre.equalsIgnoreCase)
    // PISTA: retorna el Producto o null si no lo encuentra
    // TODO: public Producto buscarProducto(String nombre) {
    // TODO:     for (Producto p : productos) {
    // TODO:         if (p.getNombre().equalsIgnoreCase(nombre)) {
    // TODO:             return p;
    // TODO:         }
    // TODO:     }
    // TODO:     return null;
    // TODO: }

    // PASO 3.6: Método agregarAlCarrito
    // PISTA: recibe nombre y cantidad
    // PISTA: busca el producto con buscarProducto()
    // PISTA: si no existe, lanza excepción
    // PISTA: agrega al carrito
    // PISTA: resta stock del producto
    // TODO: public void agregarAlCarrito(String nombre, int cantidad) throws IllegalArgumentException {
    // TODO:     Producto p = buscarProducto(nombre);
    // TODO:     if (p == null) {
    // TODO:         throw new IllegalArgumentException("Producto no encontrado");
    // TODO:     }
    // TODO:     carrito.agregarProducto(p, cantidad);
    // TODO:     p.restarStock(cantidad);
    // TODO: }

    // PASO 3.7: Método generarFactura
    // PISTA: recibe descuento (double) en porcentaje
    // PISTA: calcula subtotal con carrito.calcularSubtotal()
    // PISTA: aplica descuento: subtotal - (subtotal * descuento / 100)
    // PISTA: calcula IVA (21%): total_con_descuento * 0.21
    // PISTA: total final = total_con_descuento + iva
    // PISTA: imprime factura con todos los valores
    // PISTA: guarda en archivo "factura_XXX.txt" con timestamp
    // TODO: public void generarFactura(double descuento) {
    // TODO:     if (carrito.estaVacio()) {
    // TODO:         System.out.println("❌ Carrito vacío");
    // TODO:         return;
    // TODO:     }
    // TODO:
    // TODO:     double subtotal = carrito.calcularSubtotal();
    // TODO:     double descuentoAplicado = subtotal * descuento / 100;
    // TODO:     double conDescuento = subtotal - descuentoAplicado;
    // TODO:     double iva = conDescuento * 0.21;
    // TODO:     double total = conDescuento + iva;
    // TODO:
    // TODO:     // Imprime factura
    // TODO:     System.out.println("\n========== FACTURA ==========");
    // TODO:     System.out.println("Subtotal: " + String.format("%.2f", subtotal) + "€");
    // TODO:     if (descuento > 0) {
    // TODO:         System.out.println("Descuento (" + descuento + "%): -" + String.format("%.2f", descuentoAplicado) + "€");
    // TODO:     }
    // TODO:     System.out.println("IVA (21%): " + String.format("%.2f", iva) + "€");
    // TODO:     System.out.println("TOTAL: " + String.format("%.2f", total) + "€");
    // TODO:     System.out.println("=============================\n");
    // TODO:
    // TODO:     // Guarda en archivo
    // TODO:     guardarFactura(subtotal, descuentoAplicado, iva, total);
    // TODO: }

    // PASO 3.8: Método privado guardarFactura
    // PISTA: crea un String con timestamp para el nombre: factura_2026-04-29_19-30-45.txt
    // PISTA: escribe los datos en el archivo con Files.write() y StandardOpenOption.CREATE
    // TODO: private void guardarFactura(double subtotal, double desc, double iva, double total) {
    // TODO:     try {
    // TODO:         LocalDateTime ahora = LocalDateTime.now();
    // TODO:         String timestamp = ahora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
    // TODO:         String nombre = "factura_" + timestamp + ".txt";
    // TODO:
    // TODO:         String contenido = "=== FACTURA ===\n" +
    // TODO:             "Subtotal: " + String.format("%.2f", subtotal) + "€\n" +
    // TODO:             "Descuento: " + String.format("%.2f", desc) + "€\n" +
    // TODO:             "IVA (21%): " + String.format("%.2f", iva) + "€\n" +
    // TODO:             "TOTAL: " + String.format("%.2f", total) + "€\n";
    // TODO:
    // TODO:         Path path = Paths.get(nombre);
    // TODO:         Files.write(path, contenido.getBytes(), StandardOpenOption.CREATE);
    // TODO:         System.out.println("✅ Factura guardada: " + nombre);
    // TODO:     } catch (Exception e) {
    // TODO:         System.out.println("❌ Error guardando factura: " + e.getMessage());
    // TODO:     }
    // TODO: }

    // PASO 3.9: Getter para carrito
    // TODO: public Carrito getCarrito() {
    // TODO:     return carrito;
    // TODO: }
}
