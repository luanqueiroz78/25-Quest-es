import java.util.Scanner;
import java.util.InputMismatchException;

public class CaixaDeLoja {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TOTAL_TRANSACOES = 15;
        double totalVista = 0.0;
        double totalPrazo = 0.0;

        System.out.println(" Análise de " + TOTAL_TRANSACOES + " Transações da Loja");

        for (int i = 1; i <= TOTAL_TRANSACOES; i++) {
            double valor = 0.0;
            char codigo = ' ';

            System.out.println("\n Transação " + i + " ");

            while (codigo != 'V' && codigo != 'P') {
                System.out.print("Digite o código (V - Vista, P - Prazo): ");
                String input = scanner.next().toUpperCase();
                if (input.length() == 1) {
                    codigo = input.charAt(0);
                } else {
                    System.out.println("Erro: Código inválido. Tente novamente.");
                }
            }

            while (valor <= 0) {
                try {
                    System.out.print("Digite o valor da transação: R$ ");
                    valor = scanner.nextDouble();
                    if (valor <= 0) {
                        System.out.println("O valor deve ser positivo.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Valor inválido. Digite um número.");
                    scanner.next();
                }
            }

            if (codigo == 'V') {
                totalVista += valor;
            } else {
                totalPrazo += valor;
            }
        }

        scanner.close();

        double totalGeral = totalVista + totalPrazo;
        double valorPrimeiraPrestacao = totalPrazo / 3.0;

        String separador = repetirString("-", 50);

        System.out.println("\n" + separador);
        System.out.println("RESULTADOS GERAIS DAS TRANSAÇÕES");
        System.out.println(separador);

        System.out.printf("Valor Total à Vista:         R$ %.2f\n", totalVista);
        System.out.printf("Valor Total a Prazo:         R$ %.2f\n", totalPrazo);
        System.out.printf("Valor Total Geral:           R$ %.2f\n", totalGeral);
        System.out.println(separador);
        System.out.printf("Valor da 1ª Prestação (3x):  R$ %.2f\n", valorPrimeiraPrestacao);
        System.out.println(separador);
    }

    private static String repetirString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}