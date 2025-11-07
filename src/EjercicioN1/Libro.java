package EjercicioN1;

public class Libro {
    protected String titulo;
    protected String autor;


    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;

    }

    public String getTitulo() {
        return titulo;
    }


    public String getAutor() {
        return autor;
    }

    public void verInformacion() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
    }



}
