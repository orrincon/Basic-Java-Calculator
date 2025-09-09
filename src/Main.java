import java.util.Scanner;
public class Main{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            // Mostrar el menú al inicio de cada operación
            System.out.println("***************************************");
            System.out.println("Bienvenido a el programa de calculadora");
            System.out.println("***************************************");
            System.out.println();
            System.out.println("Opción 1: realiza una suma de 2 número de tipo double");
            System.out.println("Opción 2: realiza una resta de 2 números de tipo double");
            System.out.println("Opción 3: realiza una multiplicación de 2 números de tipo double");
            System.out.println("Opción 4: realiza una división de 2 números de tipo double");
            System.out.println("Opción 5: eleva un número a una potencia");
            System.out.println("Opción 6: Salir del programa");


            double a = 0;
            double b = 0;
            int operacion = 0;
            double resultado = 0;

            try {
                System.out.print("Ingresa el valor de la operación seleccionada: ");
                operacion = scanner.nextInt();

                if (operacion == 6) {
                    continuar = false;
                    System.out.println("¡Gracias por usar la calculadora!");
                    break;
                }

                if (operacion < 1 || operacion > 5) {
                    System.out.println("La opción seleccionada no es válida");
                    continue; // Saltar al siguiente ciclo del bucle
                }

                System.out.print("\nIngresa el primer valor: ");
                a = scanner.nextDouble();

                System.out.print("\nIngresa el segundo valor: ");
                b = scanner.nextDouble();

                // Realiza la operación seleccionada
                if (operacion == 1) {
                    resultado = Calculadora.sumar(a, b);
                    System.out.println("Resultado: " + a + " + " + b + " = " + resultado);
                } else if (operacion == 2) {
                    resultado = Calculadora.restar(a, b);
                    System.out.println("Resultado: " + a + " - " + b + " = " + resultado);
                } else if (operacion == 3) {
                    resultado = Calculadora.multiplicar(a, b);
                    System.out.println("Resultado: " + a + " * " + b + " = " + resultado);
                } else if (operacion == 4) {
                    resultado = Calculadora.dividir(a, b);
                    System.out.println("Resultado: " + a + " / " + b + " = " + resultado);
                } else if (operacion == 5) {
                    resultado = Calculadora.exponente(a, b);
                    System.out.println("Resultado: " + a + " a la potencia " + b + " = " + resultado);
                }

                System.out.println(); // Linea en blanco para separar operaciones
            } catch (Exception e) {
                System.out.println("Error: debes ingresar números válidos!");
                scanner.next(); // Limpia la entrada incorrecta

            }
        }
        scanner.close();
    }
}