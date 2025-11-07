package EjercicioN1;


public class Main {
    public static void main(String[] args) {

        Libro libro = new Libro("Cien Años de Soledad", "Gabriel García Márquez");
        libro.verInformacion();


        GeneracionDeReportes reporte = new GeneracionDeReportes();
        reporte.generarReporte(libro);

        Persistencia persistencia = new Persistencia();
        persistencia.guardarLibro(libro);

    }
}