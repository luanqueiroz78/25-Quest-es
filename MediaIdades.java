import java.util.Scanner;

public class MediaIdades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade;
        int somaIdades = 0;
        int contador = 0;

        while (true) {
            idade = scanner.nextInt();

            if (idade == 0) {
                break;
            }

            somaIdades += idade;
            contador++;
        }

        double media = (contador > 0) ? (double) somaIdades / contador : 0.0;

        System.out.println(media);
        scanner.close();
    }
}