import java.util.Scanner;

public class RendimentoInvestimentos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int codigoCliente;
        int tipoInvestimento;
        double valorInvestido;

        double totalInvestidoGeral = 0.0;
        double totalJurosPagos = 0.0;

        while (true) {
            codigoCliente = scanner.nextInt();

            if (codigoCliente <= 0) {
                break;
            }

            tipoInvestimento = scanner.nextInt();
            valorInvestido = scanner.nextDouble();

            double taxa = 0.0;
            if (tipoInvestimento == 1) {
                taxa = 0.015;
            } else if (tipoInvestimento == 2) {
                taxa = 0.02;
            } else if (tipoInvestimento == 3) {
                taxa = 0.04;
            }

            double rendimentoMensal = valorInvestido * taxa;
            totalInvestidoGeral += valorInvestido;
            totalJurosPagos += rendimentoMensal;

            System.out.println(rendimentoMensal);
        }

        System.out.println(totalInvestidoGeral);
        System.out.println(totalJurosPagos);

        scanner.close();
    }
}
