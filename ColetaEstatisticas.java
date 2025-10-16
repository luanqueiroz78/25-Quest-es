import java.util.Scanner;

public class ColetaEstatisticas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double somaSalarios = 0.0;
        int contadorPessoas = 0;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int mulheresSalarioBaixo = 0;

        double menorSalario = Double.MAX_VALUE;
        int idadeMenorSalario = 0;
        String sexoMenorSalario = "";
        double salarioMenorSalario = 0.0;

        while (true) {
            int idade = scanner.nextInt();

            if (idade < 0) {
                break;
            }

            String sexo = scanner.next().toUpperCase();
            double salario = scanner.nextDouble();

            somaSalarios += salario;
            contadorPessoas++;

            if (idade > maiorIdade) {
                maiorIdade = idade;
            }
            if (idade < menorIdade) {
                menorIdade = idade;
            }

            if (sexo.equals("F") && salario <= 200.0) {
                mulheresSalarioBaixo++;
            }

            if (salario < menorSalario) {
                menorSalario = salario;
                idadeMenorSalario = idade;
                sexoMenorSalario = sexo;
                salarioMenorSalario = salario;
            }
        }

        double mediaSalarios = (contadorPessoas > 0) ? somaSalarios / contadorPessoas : 0.0;

        System.out.println(mediaSalarios);
        System.out.println(maiorIdade);
        System.out.println(menorIdade);
        System.out.println(mulheresSalarioBaixo);

        System.out.println(idadeMenorSalario + " " + sexoMenorSalario + " " + salarioMenorSalario);

        scanner.close();
    }
}