package EjercicioN3;

public class Main {
    public static void main(String[] args) {

        Persona persona = new Persona("Juan Perez", 30);


        AutenticacionUsuario autenticacion = new AutenticacionUsuario();
        boolean autenticado = autenticacion.autenticar("juanpepas30", "032532728pepaso");

        if (autenticado) {
            System.out.println("Autenticación exitosa.");


            ValidacionUsuario validacion = new ValidacionUsuario();
            if (validacion.esMayorDeEdad(persona)) {
                System.out.println("El usuario es mayor de edad.");


                DatosUsuario datosUsuario = new DatosUsuario();
                datosUsuario.mostrarDatos(persona);
            } else if (!validacion.esMayorDeEdad(persona)) {
                System.out.println("El usuario no es mayor de edad.");
            }
        } else {
            System.out.println("Autenticación fallida.");
        }
    }
}
