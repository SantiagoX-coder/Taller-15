package EjercicioN3;

public class AutenticacionUsuario {
    public boolean autenticar(String usuario, String contrasena) {

        String usuarioValido = "juanpepas30";
        String contrasenaValida = "032532728pepaso";

        return usuario.equals(usuarioValido) && contrasena.equals(contrasenaValida);
    }
}
