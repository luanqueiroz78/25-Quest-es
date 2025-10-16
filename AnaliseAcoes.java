import java.util.Scanner;

public class AnaliseAcoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String tipoAcao;
        double lucroTotal = 0.0;
        int lucroMaiorMil = 0;
        int lucroMenorDuzentos = 0;

        while (true) {
            tipoAcao = scanner.next().toUpperCase();

            if (tipoAcao.equals("F")) {
                break;
            }

            double precoCompra = scanner.nextDouble();
            double precoVenda = scanner.nextDouble();

            double lucroPorAcao = precoVenda - precoCompra;
            lucroTotal += lucroPorAcao;

            System.out.println(lucroPorAcao);

            if (lucroPorAcao > 1000.0) {
                lucroMaiorMil++;
            } else if (lucroPorAcao < 200.0) {
                lucroMenorDuzentos++;
            }
        }

        System.out.println(lucroMaiorMil);
        System.out.println(lucroMenorDuzentos);
        System.out.println(lucroTotal);

        scanner.close();
    }
}