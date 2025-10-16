import java.util.Scanner;
import java.util.InputMismatchException;

public class Tabuada {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        boolean entradaValida = false;

        System.out.println(" Calculadora de Tabuada ");

        while (!entradaValida) {
            try {
                System.out.print("Digite um número inteiro: ");
                numero = scanner.nextInt();
                entradaValida = true;

                System.out.println("\n Tabuada de " + numero + " ");

                for (int i = 0; i <= 10; i++) {
                    int resultado = numero * i;

                    System.out.printf("%d x %2d = %d\n", numero, i, resultado);
                }

            } catch (InputMismatchException e) {

                System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
                scanner.next();
            }
        }
        
        scanner.close();
    }
}