//Consumo de agua
// import java.util.Scanner;

// public class ConsumoAgua {

//     public static void main(String[] args) {
//         // Declaración de variables
//         String nombreUsuario;
//         double lecturaInicial, lecturaFinal;
//         double consumoTotal, costoTotal;
//         final double TARIFA_POR_LITRO = 0.15;

//         // Entrada por consola
//         Scanner scanner = new Scanner(System.in);

//         System.out.print("Ingrese el nombre del usuario: ");
//         nombreUsuario = scanner.nextLine();

//         System.out.print("Ingrese la lectura inicial del mes (en litros): ");
//         lecturaInicial = scanner.nextDouble();

//         System.out.print("Ingrese la lectura final del mes (en litros): ");
//         lecturaFinal = scanner.nextDouble();

//         // Cálculos
//         consumoTotal = lecturaFinal - lecturaInicial;
//         costoTotal = consumoTotal * TARIFA_POR_LITRO;

//         // Salida
//         System.out.println("\n--- Resumen del consumo ---");
//         System.out.println("Usuario: " + nombreUsuario);
//         System.out.println("Consumo: " + (int)consumoTotal + " litros  Costo total: $" + String.format("%.2f", costoTotal));

//         scanner.close();
//     }
// }

// Conversión de unidades
// import java.util.Scanner;

// public class MenuConversiones {
//     public static void main(String[] args) {
//         //Tasas de ejemplo
//         final double COP_POR_USD = 4000.0; // 1 USD = 4000 COP
//         final double COP_POR_EUR = 4300.0; // 1 EUR = 4300 COP

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Menú de conversiones");
//         System.out.println("1) COP -> USD");
//         System.out.println("2) USD -> COP");
//         System.out.println("3) COP -> EUR");
//         System.out.print("Elige opción (1-3): ");
//         int opcion = sc.nextInt();

//         System.out.print("Ingresa el valor: ");
//         double valor = sc.nextDouble();

//         double resultado;
//         switch (opcion) {
//             case 1: // COP a USD
//                 resultado = valor / COP_POR_USD;
//                 System.out.printf("Resultado: %.2f USD%n", resultado);
//                 break;
//             case 2: // USD a COP
//                 resultado = valor * COP_POR_USD;
//                 System.out.printf("Resultado: %.2f COP%n", resultado);
//                 break;
//             case 3: // COP a EUR
//                 resultado = valor / COP_POR_EUR;
//                 System.out.printf("Resultado: %.2f EUR%n", resultado);
//                 break;
//             default:
//                 System.out.println("Opción no válida.");
//         }

//         sc.close();
//     }
// }

//Iva categoría
// import java.util.Scanner;

// public class IvaPorCategoria {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Categoría (general, alimentos, exento): ");
//         String categoria = sc.nextLine().trim().toLowerCase();

//         System.out.print("Precio base: ");
//         double base = sc.nextDouble();

//         double tasaIva;
//         // Categorías extra irían acá 
//         switch (categoria) {
//             case "general":
//             case "tecnologia":
//             case "ropa":
//                 tasaIva = 0.19; // 19%
//                 break;
//             case "alimentos":
//             case "libros":
//             case "canasta":
//                 tasaIva = 0.05; // 5%
//                 break;
//             case "exento":
//             case "salud":
//                 tasaIva = 0.00; // 0%
//                 break;
//             default:
//                 System.out.println("Categoría no válida. Usa: general, alimentos o exento.");
//                 sc.close();
//                 return;
//         }

//         double iva = base * tasaIva;
//         double total = base + iva;

//         System.out.printf("Subtotal: %.2f%n", base);
//         System.out.printf("IVA (%.0f%%): %.2f%n", tasaIva * 100, iva);
//         System.out.printf("Total: %.2f%n", total);

//         sc.close();
//     }
// }


//Lecturas
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// public class EstadisticasLecturas {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Cantidad de lecturas (N): ");
//         int n = sc.nextInt();

//         if (n <= 0) {
//             System.out.println("N debe ser mayor que 0.");
//             sc.close();
//             return;
//         }

//         List<Double> lecturas = new ArrayList<>();
//         for (int i = 1; i <= n; i++) {
//             System.out.print("Valor #" + i + ": ");
//             lecturas.add(sc.nextDouble());
//         }
//         sc.close();

//         double suma = 0.0;
//         double min = Double.POSITIVE_INFINITY;
//         double max = Double.NEGATIVE_INFINITY;

//         // foreach sobre la lista
//         for (double v : lecturas) {
//             suma += v;
//             if (v < min) min = v;
//             if (v > max) max = v;
//         }

//         double promedio = suma / n;

//         System.out.println("\n=== Lecturas ===");
//         int idx = 1;
//         for (double v : lecturas) {
//             System.out.printf("%d) %.2f%n", idx++, v);
//         }

//         System.out.printf("%nPromedio: %.2f%n", promedio);
//         System.out.printf("Mínimo: %.2f%n", min);
//         System.out.printf("Máximo: %.2f%n", max);
//     }
// }
