package EjercicioN2;

public class GeneracionEtiquetas {
    public void generarEtiqueta(Producto producto) {
        System.out.println("Generando etiqueta para el producto....");
        System.out.println("--------------------------------------------------");
        System.out.println("Etiqueta:");
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio: $" + producto.getPrecio());
        System.out.println("--------------------------------------------------");
    }
}
