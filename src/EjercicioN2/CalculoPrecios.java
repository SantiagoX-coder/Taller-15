package EjercicioN2;

public class CalculoPrecios {
    public double calcularPrecioConImpuesto(Producto producto, double impuesto) {
        return producto.getPrecio() + (producto.getPrecio() * impuesto / 100);
    }
}
