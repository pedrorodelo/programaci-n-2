import java.util.Scanner;

/**
 *
 * @author ESTUDIANTES
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        String nombre = lector.nextLine();

        System.out.println("Ingrese su apellido: ");
        String apellido = lector.nextLine();

        System.out.println("Ingrese su edad: ");
        int edad = lector.nextInt();
        lector.nextLine(); // limpiar buffer

        System.out.println("Ingrese su sexo (Masculino/Femenino): ");
        String sexo = lector.nextLine();

        System.out.println("Nombre completo: " + nombre + " " + apellido);

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }

        if (sexo.equalsIgnoreCase("Masculino")) {
            System.out.println("Es un Hombre.");
        } else {
            System.out.println("Es una Mujer.");
        }

        lector.close();
    }
}
