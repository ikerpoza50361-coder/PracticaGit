import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final StringBuilder cad = new StringBuilder();
    public static void main(String[] args) {
        opciones();

    }
    public static void opciones () {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("""
                                        ---Menu de Opciones---
                a) Solicitar una cadena de caracteres.
                b) Visualizar el caracter de la posicion x de una cadena de caracteres.
                c) Convertir la cadena de caracteres en un numero entero.
                d) Convertir la cadena de caracteres en una fecha.
                e) Finalizar
                """);
            System.out.println("Dime la opcion que quieres:");
            String respuesta = sc.nextLine();
            if (respuesta.length() > 1) {
                System.out.println("Opcion incorrecta, vuelve a probar:");
                opciones();
            }
            respuesta = respuesta.toLowerCase();
            char opcion = respuesta.charAt(0);
            switch (opcion) {
                case 'a':
                    caso1();
                    break;
                case 'b':
                    caso2();
                    break;
                case 'c':
                    caso3();
                    break;
                case 'd':
                    caso4();
                    break;
                case 'e':
                    System.out.println("Se finalizo el programa");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcion incorrecta, vuelve a probar");
                    opciones();
                    break;
            }
        }
        catch (DateTimeParseException e) {
            System.out.println("La cadena no es una fecha");
            caso1();
        }
        catch (NumberFormatException e) {
            System.out.println("El numero no es un numero entero");
            caso1();
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println("No has introducido nada, vuelve a probar\n");
            opciones();
        }
    }
    public static void caso1 () {
        Scanner sc = new Scanner(System.in);
        cad.delete(0, cad.length());
        System.out.println("Dime la cadena de caracteres");
        String cad1 = sc.nextLine();
        if (cad1.isEmpty()) {
            System.out.println("No has introducido nada, vuelve a probar");
            caso1();
        }
        cad.append(cad1);
        opciones();
    }
    public static void caso2 () {
        Scanner sc = new Scanner(System.in);
        if (cad.toString().isEmpty()) {
            System.out.println("No hay nada en la cadena");
            caso1();
        }
        System.out.println(cad);
        System.out.println("Dime el caracter que quieres visualizar");
        int caracter = sc.nextInt();
        char mostrar = cad.charAt(caracter);
        System.out.println(mostrar);
        opciones();
    }
    public static void caso3 () {
        int numero = Integer.parseInt(cad.toString());
        System.out.println(numero);
        opciones();
    }
    public static void caso4 () {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha = LocalDate.parse(cad.toString(),dtf);
        System.out.println(fecha);
        opciones();
    }
}