import java.util.Scanner;

public class AudienciaCanais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int canal;
        int totalAudiencia = 0;
        int audiencia4 = 0;
        int audiencia5 = 0;
        int audiencia7 = 0;
        int audiencia12 = 0;

        while (true) {
            canal = scanner.nextInt();

            if (canal == 0) {
                break;
            }

            int pessoas = scanner.nextInt();
            totalAudiencia += pessoas;

            if (canal == 4) {
                audiencia4 += pessoas;
            } else if (canal == 5) {
                audiencia5 += pessoas;
            } else if (canal == 7) {
                audiencia7 += pessoas;
            } else if (canal == 12) {
                audiencia12 += pessoas;
            }
        }

        double p4 = (totalAudiencia > 0) ? (double) audiencia4 * 100 / totalAudiencia : 0.0;
        double p5 = (totalAudiencia > 0) ? (double) audiencia5 * 100 / totalAudiencia : 0.0;
        double p7 = (totalAudiencia > 0) ? (double) audiencia7 * 100 / totalAudiencia : 0.0;
        double p12 = (totalAudiencia > 0) ? (double) audiencia12 * 100 / totalAudiencia : 0.0;

        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p7);
        System.out.println(p12);

        scanner.close();
    }
}