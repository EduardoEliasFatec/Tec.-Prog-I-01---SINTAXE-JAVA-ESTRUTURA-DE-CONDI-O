package view;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;
        double num1, num2, resultado;

        System.out.println("Menu de opções:");
        System.out.println("1. Somar dois números");
        System.out.println("2. Subtrair dois números");
        System.out.println("3. Multiplicar dois números");
        System.out.println("4. Dividir dois números");
        System.out.println("5. Raiz quadrada de um número");
        System.out.println("Digite a opção desejada: ");

        opcao = scanner.nextInt();

        switch (opcao) {

            case 1:
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();

                resultado = num1 + num2;

                System.out.println("Resultado: " + resultado);
                break;

            case 2:
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();

                resultado = num1 - num2;

                System.out.println("Resultado: " + resultado);
                break;

            case 3:
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();

                resultado = num1 * num2;

                System.out.println("Resultado: " + resultado);
                break;

            case 4:
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();

                resultado = num1 / num2;

                System.out.println("Resultado: " + resultado);
                break;

            case 5:
                System.out.print("Digite um número: ");
                num1 = scanner.nextDouble();

                resultado = Math.sqrt(num1);

                System.out.println("Raiz quadrada: " + resultado);
                break;

            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}