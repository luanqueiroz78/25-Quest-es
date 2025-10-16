import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LucroDeTeatro {

    private static String repetirString(String str, int vezes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        final double PRECO_INICIAL = 5.00;
        final int INGRESSOS_INICIAIS = 120;
        final double DESPESAS_FIXAS = 200.00;
        final double VARIACAO_PRECO = 0.50;
        final int VARIACAO_INGRESSOS = 26;
        final double PRECO_MINIMO = 1.00;
        final int LARGURA_SEPARADOR = 60;

        double lucroMaximo = Double.MIN_VALUE;
        double precoLucroMaximo = 0.00;
        int ingressosLucroMaximo = 0;

        String separador = repetirString("=", LARGURA_SEPARADOR);

        System.out.println(separador);
        System.out.printf("| %-10s | %-15s | %-10s | %-12s |\n", 
        "Preço (R$)", "Ingressos Vend.", "Receita (R$)", "Lucro (R$)");
        System.out.println(separador);

        for (double preco = PRECO_INICIAL; preco >= PRECO_MINIMO; preco -= VARIACAO_PRECO) {


            double diferencaPreco = PRECO_INICIAL - preco;

            long numDescontos = Math.round(diferencaPreco / VARIACAO_PRECO);

            int ingressosVendidos = INGRESSOS_INICIAIS + (int) (numDescontos * VARIACAO_INGRESSOS);

            double receita = preco * ingressosVendidos;
            double lucro = receita - DESPESAS_FIXAS;

            if (lucro > lucroMaximo) {
                lucroMaximo = lucro;
                precoLucroMaximo = preco;
                ingressosLucroMaximo = ingressosVendidos;
            }


            System.out.printf("| R$ %-7.2f | %-15d | R$ %-7.2f | R$ %-7.2f |\n", 
            preco, ingressosVendidos, receita, lucro);
        }

        System.out.println(separador);

        System.out.println("\n Resumo de Lucro Máximo ");
        System.out.printf("Lucro Máximo:            R$ %.2f\n", lucroMaximo);
        System.out.printf("Preço Ideal do Ingresso: R$ %.2f\n", precoLucroMaximo);
        System.out.printf("Ingressos Vendidos:      %d\n", ingressosLucroMaximo);
    }
}