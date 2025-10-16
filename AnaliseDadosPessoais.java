import java.util.Scanner;
import java.util.InputMismatchException;

public class AnaliseDadosPessoais {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TOTAL_PESSOAS = 5;

        int countMais50 = 0;
        int count10a20 = 0;
        double somaAltura10a20 = 0.0;
        int countMenos40Kg = 0;

        System.out.println("Análise de Dados Pessoais (" + TOTAL_PESSOAS + " Pessoas)");

        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            System.out.println("\n Pessoa " + i + " ");

            int idade = lerInt(scanner, "Idade: ");

            double altura = lerDouble(scanner, "Altura (m): ");

            double peso = lerDouble(scanner, "Peso (kg): ");

            if (idade > 50) {
                countMais50++;
            }

            if (idade >= 10 && idade <= 20) {
                somaAltura10a20 += altura;
                count10a20++;
            }

            if (peso < 40.0) {
                countMenos40Kg++;
            }
        }

        scanner.close();

        double mediaAlturas = (count10a20 > 0) ? somaAltura10a20 / count10a20 : 0.0;
        double porcentagemPesoMenos40 = ((double) countMenos40Kg / TOTAL_PESSOAS) * 100;

        System.out.println("\n" + repetirString("=", 55));
        System.out.println("RESUMO DA ANÁLISE");
        System.out.println(repetirString("=", 55));

        System.out.printf("Pessoas com mais de 50 anos: %d\n", countMais50);
        System.out.printf("Média das alturas (10-20 anos): %.2f m\n", mediaAlturas);
        System.out.printf("Porcentagem com peso < 40 kg: %.2f%%\n", porcentagemPesoMenos40);

        System.out.println(repetirString("=", 55));
    }

    private static int lerInt(Scanner scanner, String prompt) {
        int valor = -1;
        while (valor < 0) {
            try {
                System.out.print(prompt);
                valor = scanner.nextInt();
                if (valor < 0) System.out.println("Erro: Deve ser não-negativo.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro.");
                scanner.next();
            }
        }
        return valor;
    }

    private static double lerDouble(Scanner scanner, String prompt) {
        double valor = 0.0;
        while (valor <= 0.0) {
            try {
                System.out.print(prompt);
                valor = scanner.nextDouble();
                if (valor <= 0.0) System.out.println("Erro: Deve ser positivo.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número.");
                scanner.next();
            }
        }
        return valor;
    }

    private static String repetirString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}