import java.util.Scanner;

public class PesquisaMercado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalEntrevistados = 10;

        int totalSim = 0;
        int totalNao = 0;
        int mulheresSim = 0;
        int homensNao = 0;

        int totalHomens = 0;

        for (int i = 0; i < totalEntrevistados; i++) {
            String sexo = scanner.next().toUpperCase();
            String resposta = scanner.next().toUpperCase();

            if (resposta.equals("S")) {
                totalSim++;
            } else if (resposta.equals("N")) {
                totalNao++;
            }

            if (sexo.equals("F") && resposta.equals("S")) {
                mulheresSim++;
            } else if (sexo.equals("M")) {
                totalHomens++;
                if (resposta.equals("N")) {
                    homensNao++;
                }
            }
        }

        double porcentagemHomensNao = (totalHomens > 0) ? (double) homensNao * 100 / totalHomens : 0.0;

        System.out.println(totalSim);
        System.out.println(totalNao);
        System.out.println(mulheresSim);
        System.out.println(porcentagemHomensNao);

        scanner.close();
    }
}