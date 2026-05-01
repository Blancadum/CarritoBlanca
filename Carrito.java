import java.util.ArrayList;

/**
 * PASO 2: Clase Carrito
 *
 * Gestiona los productos que el cliente quiere comprar
 */
public class Carrito {

    // PASO 2.1: Atributos
    // PISTA: necesitas 2 ArrayList - uno para Productos, otro para cantidades
    // TODO: private ArrayList<Producto> items;
    // TODO: private ArrayList<Integer> cantidades;

    // PASO 2.2: Constructor
    // PISTA: inicializa ambos ArrayList como new ArrayList<>()
    // TODO: public Carrito() {
    // TODO:     items = new ArrayList<>();
    // TODO:     cantidades = new ArrayList<>();
    // TODO: }

    // PASO 2.3: Método agregarProducto
    // PISTA: recibe Producto y cantidad (int)
    // PISTA: valida que cantidad > 0, si no throw IllegalArgumentException
    // PISTA: valida que producto.tieneStock(cantidad), si no throw
    // PISTA: agrega a items y cantidad a cantidades
    // TODO: public void agregarProducto(Producto p, int cantidad) throws IllegalArgumentException {
    // TODO:     if (cantidad <= 0) {
    // TODO:         throw new IllegalArgumentException("Cantidad debe ser > 0");
    // TODO:     }
    // TODO:     if (!p.tieneStock(cantidad)) {
    // TODO:         throw new IllegalArgumentException("No hay stock suficiente");
    // TODO:     }
    // TODO:     items.add(p);
    // TODO:     cantidades.add(cantidad);
    // TODO:     System.out.println("✅ Agregado al carrito");
    // TODO: }

    // PASO 2.4: Método verCarrito
    // PISTA: recorre ambos ArrayList
    // PISTA: imprime: "1x Laptop (899.99€)"
    // TODO: public void verCarrito() {
    // TODO:     if (estaVacio()) {
    // TODO:         System.out.println("📭 Carrito vacío");
    // TODO:         return;
    // TODO:     }
    // TODO:     System.out.println("=== CARRITO ===");
    // TODO:     for (int i = 0; i < items.size(); i++) {
    // TODO:         Producto p = items.get(i);
    // TODO:         int cant = cantidades.get(i);
    // TODO:         System.out.println(cant + "x " + p.getNombre() + " (" + p.getPrecio() + "€)");
    // TODO:     }
    // TODO: }

    // PASO 2.5: Método calcularSubtotal
    // PISTA: retorna suma de (precio × cantidad) para cada item
    // TODO: public double calcularSubtotal() {
    // TODO:     double subtotal = 0;
    // TODO:     for (int i = 0; i < items.size(); i++) {
    // TODO:         Producto p = items.get(i);
    // TODO:         int cant = cantidades.get(i);
    // TODO:         subtotal += p.getPrecio() * cant;
    // TODO:     }
    // TODO:     return subtotal;
    // TODO: }

    // PASO 2.6: Método estaVacio
    // PISTA: retorna true si items.size() == 0
    // TODO: public boolean estaVacio() {
    // TODO:     return items.size() == 0;
    // TODO: }

    // PASO 2.7: Método eliminarProducto
    // PISTA: recibe index (int)
    // PISTA: elimina de items y cantidades en la misma posición
    // TODO: public void eliminarProducto(int index) {
    // TODO:     if (index >= 0 && index < items.size()) {
    // TODO:         items.remove(index);
    // TODO:         cantidades.remove(index);
    // TODO:         System.out.println("✅ Eliminado del carrito");
    // TODO:     } else {
    // TODO:         System.out.println("❌ Índice inválido");
    // TODO:     }
    // TODO: }

    // PASO 2.8: Getter para items (necesario para Main)
    // TODO: public ArrayList<Producto> getItems() {
    // TODO:     return items;
    // TODO: }

    // PASO 2.9: Getter para cantidades (necesario para Main)
    // TODO: public ArrayList<Integer> getCantidades() {
    // TODO:     return cantidades;
    // TODO: }
}
