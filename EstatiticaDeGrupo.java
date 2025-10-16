import java.util.Scanner;
import java.util.InputMismatchException;

public class EstatiticaDeGrupo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int N = 10;
        final int LARGURA = 65;
        
        int somaIdade = 0;
        int cPeso90AltMenos150 = 0;
        int c10a30Mais190 = 0;
        int cMais190 = 0;

        System.out.println(" Análise de Dados de " + N + " Pessoas ");

        for (int i = 1; i <= N; i++) {
            System.out.println("\n Pessoa " + i + " ");
            
            int idade = lerInt(scanner, "Idade: ");
            double peso = lerDouble(scanner, "Peso (kg): ");
            double altura = lerDouble(scanner, "Altura (m): ");
            
            somaIdade += idade;
            
            if (peso > 90.0 && altura < 1.50) {
                cPeso90AltMenos150++;
            }
            
            if (altura > 1.90) {
                cMais190++;
                if (idade >= 10 && idade <= 30) {
                    c10a30Mais190++;
                }
            }
        }
        
        scanner.close();

        double mediaIdade = somaIdade / (double) N;
        
        double porcentagem;
        if (cMais190 > 0) {
            porcentagem = ((double) c10a30Mais190 / cMais190) * 100;
        } else {
            porcentagem = 0.0;
        }

        String sep = repetirString("=", LARGURA);
        System.out.println("\n" + sep);
        System.out.println("RESULTADOS ESTATÍSTICOS");
        System.out.println(sep);

        System.out.printf("1. Média das idades: %.2f anos\n", mediaIdade);
        System.out.printf("2. Pessoas com Peso > 90 kg E Altura < 1,50 m: %d\n", cPeso90AltMenos150);
        System.out.printf("3. Porcentagem (10-30 anos) entre os que medem > 1,90 m: %.2f%%\n", porcentagem);
        
        if (cMais190 == 0) {
            System.out.println("   (Não houve pessoas com altura > 1,90 m para calcular a porcentagem.)");
        }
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

    private static String repetirString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}

