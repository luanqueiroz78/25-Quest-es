import java.util.Scanner;
import java.util.InputMismatchException;

public class AnaliseDemografica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int N = 6;
        
        int c1 = 0;
        int c2 = 0;
        int sIdade = 0;
        int c3 = 0;
        int c4 = 0;

        System.out.println("Análise Demográfica de " + N + " Pessoas ");
        System.out.println("Códigos: Olhos(A,P,V,C) | Cabelos(P,C,L,R)");

        for (int i = 1; i <= N; i++) {
            System.out.println("\n Pessoa " + i + " ");
            
            int idade = lerInt(scanner, "Idade: ");
            double peso = lerDouble(scanner, "Peso (kg): ");
            double altura = lerDouble(scanner, "Altura (m): ");
            char olhos = lerChar(scanner, "Cor Olhos (A,P,V,C): ", "APVC");
            char cabelo = lerChar(scanner, "Cor Cabelos (P,C,L,R): ", "PCLR");
            
            if (idade > 50 && peso < 60.0) {
                c1++;
            }
            
            if (altura < 1.50) {
                sIdade += idade;
                c2++;
            }
            
            if (olhos == 'A') {
                c3++;
            }
            
            if (cabelo == 'R' && olhos != 'A') {
                c4++;
            }
        }
        
        scanner.close();

        double mediaIdades = (c2 > 0) ? (double) sIdade / c2 : 0.0;
        double porcentagemAzuis = ((double) c3 / N) * 100;

        String sep = repetirString("=", 60);
        System.out.println("\n" + sep);
        System.out.println("RESULTADOS DA ANÁLISE");
        System.out.println(sep);

        System.out.printf("1. Idade > 50 E Peso < 60 kg: %d\n", c1);
        System.out.printf("2. Média das idades (altura < 1,50 m): %.2f anos\n", mediaIdades);
        System.out.printf("3. Porcentagem de olhos azuis: %.2f%%\n", porcentagemAzuis);
        System.out.printf("4. Ruivas SEM olhos azuis: %d\n", c4);
        System.out.println(sep);
    }
    
    
    private static int lerInt(Scanner scanner, String prompt) {
        int valor = -1;
        while (valor < 0) {
            try {
                System.out.print(prompt);
                valor = scanner.nextInt();
                if (valor < 0) System.out.println("Erro: Deve ser não-negativo.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro.");
                scanner.next();
            }
        }
        return valor;
    }

    private static double lerDouble(Scanner scanner, String prompt) {
        double valor = 0.0;
        while (valor <= 0.0) {
            try {
                System.out.print(prompt);
                valor = scanner.nextDouble();
                if (valor <= 0.0) System.out.println("Erro: Deve ser positivo.");
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número.");
                scanner.next();
            }
        }
        return valor;
    }

    private static char lerChar(Scanner scanner, String prompt, String opcoesValidas) {
        char caractere = ' ';
        while (opcoesValidas.indexOf(caractere) == -1) {
            System.out.print(prompt);
            String input = scanner.next().toUpperCase();
            if (input.length() == 1) {
                caractere = input.charAt(0);
                if (opcoesValidas.indexOf(caractere) == -1) {
                    System.out.println("Erro: Código inválido. Use: " + opcoesValidas);
                }
            } else {
                System.out.println("Erro: Digite apenas um caractere.");
            }
        }
        return caractere;
    }

    private static String repetirString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}