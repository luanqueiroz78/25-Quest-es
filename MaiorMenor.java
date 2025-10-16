import java.util.Scanner;

public class MaiorMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        boolean primeiroNumero = true;

        while (true) {
            numero = scanner.nextInt();

            if (numero == 0) {
                break;
            }

            if (numero > 0) {
                if (primeiroNumero) {
                    maior = numero;
                    menor = numero;
                    primeiroNumero = false;
                } else {
                    if (numero > maior) {
                        maior = numero;
                    }
                    if (numero < menor) {
                        menor = numero;
                    }
                }
            }
        }

        if (!primeiroNumero) {
            System.out.println(maior);
            System.out.println(menor);
        } else {
            System.out.println(0);
            System.out.println(0);
        }

        scanner.close();
    }
}