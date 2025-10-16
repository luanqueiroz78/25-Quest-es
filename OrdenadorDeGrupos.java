import java.util.Arrays;
import java.util.Scanner;
import java.util.InputMismatchException;

public class OrdenadorDeGrupos{

    private static String repetirChar(char caractere, int vezes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            sb.append(caractere);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final int NUM_GRUPOS = 5;
        final int NUM_VALORES = 4;
        final int LARGURA_SEPARADOR = 60;
        
        double[][] grupos = new double[NUM_GRUPOS][NUM_VALORES];

        System.out.println(" Leitura dos " + NUM_GRUPOS + " Grupos de " + NUM_VALORES + " Valores ");

        for (int i = 0; i < NUM_GRUPOS; i++) {
            System.out.println("\nGrupo " + (i + 1) + ": Digite 4 valores (A, B, C, D):");
            
            for (int j = 0; j < NUM_VALORES; j++) {
                boolean entradaValida = false;
                while (!entradaValida) {
                    try {
                        System.out.printf("Valor %s: ", new String[]{"A", "B", "C", "D"}[j]);
                        grupos[i][j] = scanner.nextDouble();
                        entradaValida = true;
                    } catch (InputMismatchException e) {
                        System.out.println("Erro: Entrada inválida. Por favor, digite apenas números.");
                        scanner.next(); 
                    }
                }
            }
        }

        scanner.close();

        String separador = repetirChar('=', LARGURA_SEPARADOR);
        
        System.out.println("\n" + separador);
        System.out.println("Grupos na Ordem de Leitura:");
        System.out.println(separador);
        
        for (int i = 0; i < NUM_GRUPOS; i++) {
            System.out.println("Grupo " + (i + 1) + ": " + Arrays.toString(grupos[i]));
        }

        System.out.println("\n" + separador);
        System.out.println("Grupos Ordenados (Crescente e Decrescente):");
        System.out.println(separador);

        for (int i = 0; i < NUM_GRUPOS; i++) {

            double[] grupoCopia = Arrays.copyOf(grupos[i], NUM_VALORES);
            
            Arrays.sort(grupoCopia);
            double[] grupoCrescente = grupoCopia;

            System.out.println("\n Grupo " + (i + 1) + " ");
            
            System.out.println("Original:    " + Arrays.toString(grupos[i]));

            System.out.println("Crescente:   " + Arrays.toString(grupoCrescente));

            System.out.print("Decrescente: [");
            for (int j = NUM_VALORES - 1; j >= 0; j--) {
                System.out.printf("%.2f", grupoCrescente[j]);
                if (j > 0) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }
}