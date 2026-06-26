
import java.util.Scanner;

public class CalculadoraInterativa {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            exibirMenu(); // Chamada de um Procedimento
            int opcao = input.nextInt();

            if (opcao == 6) {
                System.out.println("Saindo da calculadora...\n");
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

            processarOperacao(opcao, num1, num2); // Chamada de um Procedimento
        }
        input.close();
    }

    // === PROCEDIMENTO (Não retorna valor, apenas exibe o menu) ===
    public static void exibirMenu() {
        System.out.println("=== Calculadora Interativa ===");
        System.out.println("1. Soma");
        System.out.println("2. Subtração");
        System.out.println("3. Multiplicação");
        System.out.println("4. Divisão");
        System.out.println("5. Potência");
        System.out.println("6. Sair");
        System.out.print("Escolha uma opção (1-6): ");
    }

    // === PROCEDIMENTO (Controla o fluxo do switch) ===
    public static void processarOperacao(int opcao, double num1, double num2) {
        double resultado = 0;

        switch (opcao) {
            case 1:
                resultado = somar(num1, num2); // Chamada de uma Função
                System.out.println("Resultado: " + num1 + " + " + num2 + " = " + resultado + "\n");
                gerenciarAcumulador(resultado, true);
                break;

            case 2:
                resultado = subtrair(num1, num2); // Chamada de uma Função
                System.out.println("Resultado: " + num1 + " - " + num2 + " = " + resultado + "\n");
                gerenciarAcumulador(resultado, false);
                break;

            case 3:
                resultado = multiplicar(num1, num2); // Chamada de uma Função
                System.out.println("Resultado: " + num1 + " * " + num2 + " = " + resultado + "\n");
                break;

            case 4:
                if (num2 == 0) {
                    System.out.println("Erro: Divisão por zero!\n");
                } else {
                    resultado = dividir(num1, num2); // Chamada de uma Função
                    double resto = calcularResto(num1, num2); // Chamada de uma Função
                    System.out.println("Resultado: " + num1 + " / " + num2 + " = " + resultado + "\nResto: " + resto + "\n");
                }
                break;

            case 5:
                resultado = calcularPotencia(num1, num2); // Chamada de uma Função
                System.out.println("Resultado: " + num1 + " ^ " + num2 + " = " + resultado + "\n");
                break;
        }
    }

    // === PROCEDIMENTO (Controla o menu de repetição interno da soma/subtração) ===
    public static void gerenciarAcumulador(double resultadoInicial, boolean ehSoma) {
        double resultado = resultadoInicial;
        while (true) {
            System.out.println("1 - Informar mais um número");
            System.out.println("2 - Voltar para o menu principal");
            int subOpcao = input.nextInt();

            if (subOpcao != 1) {
                break;
            }
            System.out.print("Informe mais um número: ");
            double novoNum = input.nextDouble();

            if (ehSoma) {
                resultado = somar(resultado, novoNum);
            } else {
                resultado = subtrair(resultado, novoNum);
            }
            System.out.println("Resultado acumulado: " + resultado + "\n");
        }
    }

    // === FUNÇÕES (Calculam e retornam um valor double) ===
    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

    public static double calcularResto(double a, double b) {
        return a % b;
    }

    public static double calcularPotencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }
}
