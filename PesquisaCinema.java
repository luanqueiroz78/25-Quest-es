import java.util.Scanner;

public class PesquisaCinema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalEspectadores = 15;

        int somaIdadeOtimo = 0;
        int contadorOtimo = 0;

        int contadorRegular = 0;

        int contadorBom = 0;

        for (int i = 0; i < totalEspectadores; i++) {
            int idade = scanner.nextInt();
            int opiniao = scanner.nextInt();

            if (opiniao == 3) {
                somaIdadeOtimo += idade;
                contadorOtimo++;
            } else if (opiniao == 1) {
                contadorRegular++;
            } else if (opiniao == 2) {
                contadorBom++;
            }
        }

        double mediaIdadeOtimo = (contadorOtimo > 0) ? (double) somaIdadeOtimo / contadorOtimo : 0.0;
        int quantidadeRegular = contadorRegular;
        double porcentagemBom = (totalEspectadores > 0) ? (double) contadorBom * 100 / totalEspectadores : 0.0;

        System.out.println(mediaIdadeOtimo);
        System.out.println(quantidadeRegular);
        System.out.println(porcentagemBom);

        scanner.close();
    }
}