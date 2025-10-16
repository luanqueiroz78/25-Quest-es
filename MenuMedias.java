import java.util.Scanner;

public class MenuMedias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            opcao = scanner.nextInt();

            if (opcao == 1) {
                double nota1 = scanner.nextDouble();
                double nota2 = scanner.nextDouble();
                double media = (nota1 + nota2) / 2.0;
                System.out.println(media);
            } else if (opcao == 2) {
                double nota1 = scanner.nextDouble();
                double peso1 = scanner.nextDouble();
                double nota2 = scanner.nextDouble();
                double peso2 = scanner.nextDouble();
                double nota3 = scanner.nextDouble();
                double peso3 = scanner.nextDouble();
                double media = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);
                System.out.println(media);
            } else if (opcao == 3) {
                break;
            } else {
                System.out.println(0);
            }
        } while (opcao != 3);

        scanner.close();
    }
}