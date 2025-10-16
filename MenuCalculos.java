import java.util.Scanner;

public class MenuCalculos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            opcao = scanner.nextInt();
            double salario;

            if (opcao == 1) {
                salario = scanner.nextDouble();
                double novoSalario;
                if (salario <= 300.0) {
                    novoSalario = salario * 1.50;
                } else if (salario <= 500.0) {
                    novoSalario = salario * 1.25;
                } else if (salario <= 700.0) {
                    novoSalario = salario * 1.20;
                } else if (salario <= 800.0) {
                    novoSalario = salario * 1.10;
                } else {
                    novoSalario = salario * 1.05;
                }
                System.out.println(novoSalario);
            } else if (opcao == 2) {
                salario = scanner.nextDouble();
                double ferias = salario + (salario / 3.0);
                System.out.println(ferias);
            } else if (opcao == 3) {
                salario = scanner.nextDouble();
                int meses = scanner.nextInt();
                double decimoTerceiro = salario * meses / 12.0;
                System.out.println(decimoTerceiro);
            } else if (opcao == 4) {
                break;
            } else {
                System.out.println(0);
            }
        } while (opcao != 4);

        scanner.close();
    }
}