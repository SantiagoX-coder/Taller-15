package EjercicioN2;

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Laptop", 1500.00);

        DatosProducto datosProducto = new DatosProducto();
        datosProducto.mostrarDatos(producto);

        CalculoPrecios calculoPrecios = new CalculoPrecios();
        double precioConImpuesto = calculoPrecios.calcularPrecioConImpuesto(producto, 15);
        System.out.println("Precio con impuesto: $" + precioConImpuesto);

        GeneracionEtiquetas generacionEtiquetas = new GeneracionEtiquetas();
        generacionEtiquetas.generarEtiqueta(producto);
    }
}
