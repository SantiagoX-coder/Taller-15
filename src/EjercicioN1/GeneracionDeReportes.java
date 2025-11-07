package EjercicioN1;

public class GeneracionDeReportes {
     public void generarReporte(Libro libro) {
         System.out.println("Generando reporte del libro....");
         System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
         System.out.println("Reporte generado");
         System.out.println("El libro es " + libro.getTitulo() + " y el autor es " + libro.getAutor());

     }
}
