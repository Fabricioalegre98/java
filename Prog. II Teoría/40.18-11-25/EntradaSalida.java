

import java.util.Scanner;

class EntradaSalida {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Pedir al usuario que ingrese su nombre
        System.out.print("Por favor, ingresa tu nombre: ");

        // Leer el nombre ingresado por el usuario
        String nombre = scanner.nextLine();

        // Imprimir un saludo personalizado
        System.out.println("Hola, " + nombre + "! Bienvenido a la práctica de Entrada/Salida en Java.");

        // Cerrar el scanner para liberar recursos
        scanner.close();
    }
}
 