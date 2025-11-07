package EjercicioN2;

public class Producto {
    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void verInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
    }

}
