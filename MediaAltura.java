import java.util.Scanner;

public class MediaAltura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int idade;
        double altura;
        double somaAlturas = 0.0;
        int contadorPessoas = 0;

        while (true) {
            idade = scanner.nextInt();

            if (idade <= 0) {
                break;
            }

            altura = scanner.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                contadorPessoas++;
            }
        }

        double mediaAlturas = (contadorPessoas > 0) ? somaAlturas / contadorPessoas : 0.0;

        System.out.println(mediaAlturas);

        scanner.close();
    }
}