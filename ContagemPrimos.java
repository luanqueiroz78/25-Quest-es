import java.util.Scanner;

public class ContagemPrimos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int quantidadePrimos = 0;
        int totalNumeros = 10;

        for (int i = 0; i < totalNumeros; i++) {
            int numero = scanner.nextInt();
            boolean ehPrimo = true;

            if (numero <= 1) {
                ehPrimo = false;
            } else {
                for (int j = 2; j <= Math.sqrt(numero); j++) {
                    if (numero % j == 0) {
                        ehPrimo = false;
                        break;
                    }
                }
            }

            if (ehPrimo) {
                quantidadePrimos++;
            }
        }

        System.out.println(quantidadePrimos);
        scanner.close();
    }

    static boolean verificarPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }
}