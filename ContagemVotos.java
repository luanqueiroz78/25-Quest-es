import java.util.Scanner;

public class ContagemVotos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int voto;
        int cand1 = 0;
        int cand2 = 0;
        int cand3 = 0;
        int cand4 = 0;
        int nulos = 0;
        int brancos = 0;
        int totalVotos = 0;

        while (true) {
            voto = scanner.nextInt();

            if (voto == 0) {
                break;
            }

            totalVotos++;

            if (voto == 1) {
                cand1++;
            } else if (voto == 2) {
                cand2++;
            } else if (voto == 3) {
                cand3++;
            } else if (voto == 4) {
                cand4++;
            } else if (voto == 5) {
                nulos++;
            } else if (voto == 6) {
                brancos++;
            }
        }

        double porcentagemNulos = (totalVotos > 0) ? (double) nulos * 100 / totalVotos : 0.0;
        double porcentagemBrancos = (totalVotos > 0) ? (double) brancos * 100 / totalVotos : 0.0;

        System.out.println(cand1);
        System.out.println(cand2);
        System.out.println(cand3);
        System.out.println(cand4);
        System.out.println(nulos);
        System.out.println(brancos);
        System.out.println(porcentagemNulos);
        System.out.println(porcentagemBrancos);

        scanner.close();
    }
}