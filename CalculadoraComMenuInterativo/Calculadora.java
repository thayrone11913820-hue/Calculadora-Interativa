package CalculadoraComMenuInterativo;

import java.util.Scanner;

public class Calculadora {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("=== Calculadora Interativa ===");
            System.out.println("1. Soma");
            System.out.println("2. Subtração");
            System.out.println("3. Multiplicação");
            System.out.println("4. Divisão");
            System.out.println("5. Potência");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção (1-6): ");

            int opcao = input.nextInt();

            if (opcao == 6) {
                System.out.println("Saindo da calculadora...");
                break;
            }

            if (opcao < 1 || opcao > 5) {
                System.out.println("Opção inválida! Tente novamente.\n");
                continue;
            }

            System.out.print("Digite o primeiro valor: ");
            double num1 = input.nextDouble();
            System.out.print("Digite o segundo valor: ");
            double num2 = input.nextDouble();

            double resultado = 0;

            switch (opcao) {
                case 1:
                    resultado = num1 + num2;
                    System.out.println("Resultado: " + num1 + " + " + num2 + " = " + resultado + "\n");

                    while (true){
                        System.out.println();
                        System.out.println("1 - Informar mais um número ");
                        System.out.println("2- voltar para o menur principal");
                        double subOpcao = input.nextDouble();
                        if (subOpcao != 1) {
                            break;
                        }
                        System.out.print("informe mais um numero: ");
                        double novoNum = input.nextDouble();
                        resultado += novoNum;
                        System.out.println("Resultado: " + resultado);
                    }
                break;
                case 2:
                    resultado = num1 - num2;
                    System.out.println("Resultado: " + num1 + " - " + num2 + " = " + resultado + "\n");
                    while (true){
                        System.out.println();
                        System.out.println("1 - Informar mais um número ");
                        System.out.println("2- voltar para o menur principal");
                        double subOpcao = input.nextDouble();
                        if (subOpcao != 1) {
                            break;
                        }
                        System.out.print("informe mais um numero: ");
                        double novoNum = input.nextDouble();
                        resultado -= novoNum;
                        System.out.println("Resultado: " + resultado);
                    }
                    break;
                case 3:
                    resultado = num1 * num2;
                    System.out.println("Resultado: " + num1 + " * " + num2 + " = " + resultado + "\n");
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Erro: Divisão por zero!\n");
                    } else {
                        resultado = num1 / num2;
                        double resto = num1 % num2;
                        System.out.println("Resultado: " + num1 + " / " + num2 + " = " + resultado + "\n resto: " + resto + "\n");
                    }
                    break;
                case 5:
                    resultado = Math.pow(num1, num2);
                    System.out.println("Resultado: " + num1 + " ^ " + num2 + " = " + resultado + "\n");
                    break;
                default:
                    System.out.println("não tem essa opção");
            }
        }
        input.close();
    }
}
