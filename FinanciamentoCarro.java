import java.util.Scanner;
import java.text.DecimalFormat;

public class FinanciamentoCarro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double valorInicial;
        System.out.println("Calculadora de Financiamento de Carro ");
        System.out.print("Digite o valor inicial do carro (R$): ");

        if (scanner.hasNextDouble()) {
            valorInicial = scanner.nextDouble();
        } else {
            System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
            scanner.close();
            return;
        }

        System.out.println("\n");
        System.out.println("Opções de Pagamento para o Carro no valor de R$ " + df.format(valorInicial));
        System.out.println("  ");
        System.out.printf("| %-18s | %-24s | %-18s |\n", "Preço Final (R$)", "Quantidade de Parcelas", "Valor da Parcela (R$)");
        System.out.println(" ");


        double desconto = 0.20;
        double valorAVista = valorInicial * (1 - desconto);

        System.out.printf("| %-18s | %-24s | %-18s |\n",
        df.format(valorAVista),
        "À Vista (20% Desc.)",
        df.format(valorAVista));
        System.out.println("   ");


        int[] parcelas = {6, 12, 18, 24, 30, 36, 42, 48, 54, 60};
        double[] acrescimos = {0.03, 0.06, 0.09, 0.12, 0.15, 0.18, 0.21, 0.24, 0.27, 0.30};

        for (int i = 0; i < parcelas.length; i++) {
            int qtdParcelas = parcelas[i];
            double taxaAcrescimo = acrescimos[i];

            double precoFinal = valorInicial * (1 + taxaAcrescimo);
            double valorDaParcela = precoFinal / qtdParcelas;

            System.out.printf("| %-18s | %-24s | %-18s |\n",
                df.format(precoFinal),
                              qtdParcelas + "x (" + (int)(taxaAcrescimo * 100) + "% Acréscimo)",
                        df.format(valorDaParcela));
        }

        System.out.println("   ");

        scanner.close();
    }
}