import java.util.Scanner;

public class MediaPeso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contadorFaixa1 = 0;
        double somaPesoFaixa1 = 0.0;

        int contadorFaixa2 = 0;
        double somaPesoFaixa2 = 0.0;

        int contadorFaixa3 = 0;
        double somaPesoFaixa3 = 0.0;

        int contadorFaixa4 = 0;
        double somaPesoFaixa4 = 0.0;

        int totalPessoas = 15;

        for (int i = 0; i < totalPessoas; i++) {
            int idade = scanner.nextInt();
            double peso = scanner.nextDouble();

            if (idade >= 1 && idade <= 10) {
                contadorFaixa1++;
                somaPesoFaixa1 += peso;
            } else if (idade >= 11 && idade <= 20) {
                contadorFaixa2++;
                somaPesoFaixa2 += peso;
            } else if (idade >= 21 && idade <= 30) {
                contadorFaixa3++;
                somaPesoFaixa3 += peso;
            } else if (idade >= 31) {
                contadorFaixa4++;
                somaPesoFaixa4 += peso;
            }
        }

        double mediaFaixa1 = (contadorFaixa1 > 0) ? somaPesoFaixa1 / contadorFaixa1 : 0.0;
        double mediaFaixa2 = (contadorFaixa2 > 0) ? somaPesoFaixa2 / contadorFaixa2 : 0.0;
        double mediaFaixa3 = (contadorFaixa3 > 0) ? somaPesoFaixa3 / contadorFaixa3 : 0.0;
        double mediaFaixa4 = (contadorFaixa4 > 0) ? somaPesoFaixa4 / contadorFaixa4 : 0.0;

        System.out.println(mediaFaixa1);
        System.out.println(mediaFaixa2);
        System.out.println(mediaFaixa3);
        System.out.println(mediaFaixa4);

        scanner.close();
    }
}