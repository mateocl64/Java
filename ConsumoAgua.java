import java.util.Scanner;

public class ConsumoAgua {

    public static void main(String[] args) {
        // Declaración de variables
        String nombreUsuario;
        double lecturaInicial, lecturaFinal;
        double consumoTotal, costoTotal;
        final double TARIFA_POR_LITRO = 0.15;

        // Entrada por consola
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del usuario: ");
        nombreUsuario = scanner.nextLine();

        System.out.print("Ingrese la lectura inicial del mes (en litros): ");
        lecturaInicial = scanner.nextDouble();

        System.out.print("Ingrese la lectura final del mes (en litros): ");
        lecturaFinal = scanner.nextDouble();

        // Cálculos
        consumoTotal = lecturaFinal - lecturaInicial;
        costoTotal = consumoTotal * TARIFA_POR_LITRO;

        // Salida
        System.out.println("\n--- Resumen del consumo ---");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Consumo: " + (int)consumoTotal + " litros  Costo total: $" + String.format("%.2f", costoTotal));

        scanner.close();
    }
}
