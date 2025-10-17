import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("¿Qué unidad vas a ingresar? (C para Celsius, F para Fahrenheit): ");
        String unidad = input.nextLine();

        System.out.println("Ingresa el valor de la temperatura: ");
        double valor = input.nextDouble();

        System.out.println("Unidad seleccionada: " + unidad + ", Valor: " + valor);
    }
}

