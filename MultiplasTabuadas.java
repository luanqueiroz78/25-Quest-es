public class MultiplasTabuadas {

    public static void main(String[] args) {
        final int NUMERO_INICIAL = 1;
        final int NUMERO_FINAL = 10;
        final int MULTIPLICADOR_MAXIMO = 10;

        System.out.println(" Tabuadas dos Números de 1 a 10 \n");

        for (int numeroBase = NUMERO_INICIAL; numeroBase <= NUMERO_FINAL; numeroBase++) {

            System.out.println(" Tabuada de " + numeroBase + " ");

            for (int multiplicador = 0; multiplicador <= MULTIPLICADOR_MAXIMO; multiplicador++) {

                int resultado = numeroBase * multiplicador;

                System.out.printf("%2d x %2d = %3d\n", numeroBase, multiplicador, resultado);
            }

            System.out.println();
        }

        System.out.println(" Fim das Tabuadas ");
    }
}