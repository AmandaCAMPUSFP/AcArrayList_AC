import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InventarioApp {
    public static void main(String[] args) {
        // Creamos el inventario base
        List<Producto> inventario = new ArrayList<>();
        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));

        // Modificaciones Ejercicio 3
        Producto monitor = buscarPorCodigo(inventario, "P004");
        if (monitor != null) monitor.setPrecio(179.99);
        inventario.removeIf(p -> p.getCodigo().equals("P005")); // elimina Webcam
        inventario.add(new Producto("P006", "Altavoces", 35.00)); // añadimos Altavoces

        System.out.println("Inventario actual:");
        inventario.forEach(System.out::println); // muestra el inventario

        System.out.println("\n--- EJERCICIO 4 ---");

        // 1) Calcular el precio total del inventario
        double total = calcularPrecioTotal(inventario);
        System.out.printf("Precio total del inventario: " + total + "€\n" );

        // 2) Encontrar el producto más caro
        Optional<Producto> masCaro = encontrarProductoMasCaro(inventario); // devuelve el producto más caro del inventario
        if (masCaro.isPresent()) {
            System.out.println("Producto más caro: " + masCaro.get());
        } else {
            System.out.println("Inventario vacío, no hay producto más caro.");
        }

        // 3) Mostrar solo productos con precio superior a 50€
        System.out.println("\nProductos con precio superior a 50€:");
        List<Producto> caros = filtrarPrecioMayorQue(inventario, 50.0);
        if (caros.isEmpty()) {
            System.out.println("No hay productos con precio superior a 50€.");
        } else {
            caros.forEach(System.out::println);
        }
    }

    // Metodo de búsqueda
    private static Producto buscarPorCodigo(List<Producto> lista, String codigo) {
        for (Producto p : lista) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    // EJERCICIO 4 - Implementaciones

    // A) calcularPrecioTotal: suma todos los precios de la lista
    private static double calcularPrecioTotal(List<Producto> lista) {
        return lista.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    // B) encontrarProductoMasCaro: devuelve Optional<Producto> para manejar lista vacía
    private static Optional<Producto> encontrarProductoMasCaro(List<Producto> lista) {
        return lista.stream()
                .max(Comparator.comparingDouble(Producto::getPrecio));
    }

    // C) filtrarPrecioMayorQue: devuelve una lista con los productos cuyo precio > umbral
    private static List<Producto> filtrarPrecioMayorQue(List<Producto> lista, double umbral) {
        return lista.stream()
                .filter(p -> p.getPrecio() > umbral)
                .collect(Collectors.toList());
    }
}