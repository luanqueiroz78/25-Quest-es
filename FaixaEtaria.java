import java.util.Scanner;
import java.util.InputMismatchException;

public class FaixaEtaria {

    private static String repetirString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int TOTAL_PESSOAS = 8;
        final int LARGURA_SEPARADOR = 45;

        int[] contagemFaixas = new int[5];

        System.out.println(" Análise de Faixa Etária ");
        System.out.println("Por favor, insira a idade de " + TOTAL_PESSOAS + " pessoas.");

        for (int i = 0; i < TOTAL_PESSOAS; i++) {
            int idade = -1;
            boolean entradaValida = false;

            while (!entradaValida) {
                try {
                    System.out.print("Idade da Pessoa " + (i + 1) + ": ");
                    idade = scanner.nextInt();

                    if (idade >= 0 && idade <= 120) {
                        entradaValida = true;
                    } else if (idade < 0) {
                        System.out.println("Idade não pode ser negativa. Tente novamente.");
                    } else {
                        System.out.println("Idade muito alta. Insira um valor válido.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Entrada inválida. Digite um número inteiro.");
                    scanner.next();
                }
            }

            if (idade <= 15) {
                contagemFaixas[0]++;
            } else if (idade <= 30) {
                contagemFaixas[1]++;
            } else if (idade <= 45) {
                contagemFaixas[2]++;
            } else if (idade <= 60) {
                contagemFaixas[3]++;
            } else {
                contagemFaixas[4]++;
            }
        }

        scanner.close();

        String separador = repetirString("=", LARGURA_SEPARADOR);

        double totalPessoasDouble = (double) TOTAL_PESSOAS;


        double porcentagemPrimeiraFaixa = (contagemFaixas[0] / totalPessoasDouble) * 100;

        double porcentagemUltimaFaixa = (contagemFaixas[4] / totalPessoasDouble) * 100;

        System.out.println("\n" + separador);
        System.out.println("RESULTADOS DA ANÁLISE");
        System.out.println(separador);

        System.out.println("\n Quantidade de Pessoas por Faixa Etária");
        System.out.printf("1ª Faixa (Até 15 anos):     %d pessoas\n", contagemFaixas[0]);
        System.out.printf("2ª Faixa (16 a 30 anos):    %d pessoas\n", contagemFaixas[1]);
        System.out.printf("3ª Faixa (31 a 45 anos):    %d pessoas\n", contagemFaixas[2]);
        System.out.printf("4ª Faixa (46 a 60 anos):    %d pessoas\n", contagemFaixas[3]);
        System.out.printf("5ª Faixa (Acima de 60 anos): %d pessoas\n", contagemFaixas[4]);

        System.out.println("\n--- Porcentagens ---");

        System.out.printf("Porcentagem na 1ª Faixa (Até 15 anos): %.2f%%\n", porcentagemPrimeiraFaixa);

        System.out.printf("Porcentagem na 5ª Faixa (Acima de 60 anos): %.2f%%\n", porcentagemUltimaFaixa);
        System.out.println(repetirString("-", 40));
    }
}