import java.util.Scanner;

public class SomaParesPrimos {

    public static boolean ehPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int somaPares = 0;
        int somaPrimos = 0;

        System.out.println("Digite 10 números, um por vez:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            if (scanner.hasNextInt()) {
                int numero = scanner.nextInt();

                if (numero % 2 == 0) {
                    somaPares += numero;
                }

                if (ehPrimo(numero)) {
                    somaPrimos += numero;
                }
            } else {
                System.out.println("Entrada inválida. Tente novamente.");
                scanner.next();
                i--;
            }
        }

        System.out.println("Soma dos números pares: " + somaPares);
        System.out.println("Soma dos números primos: " + somaPrimos);

        scanner.close();
    }
}