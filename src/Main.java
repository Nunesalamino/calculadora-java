import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean sair = false;

        while (!sair){
            exibirMenu();
            String opcao = scanner.next();

            switch (opcao) {
                case "1": {
                    System.out.println("Digite o primeiro número: ");
                    double num1 = scanner.nextDouble();

                    System.out.println("Digite o segundo número: ");
                    double num2 = scanner.nextDouble();

                    System.out.println("Resultado: " + (num1 + num2));
                    break;
                }
                case "2": {
                    System.out.println("Digite o primeiro número: ");
                    double num1 = scanner.nextDouble();

                    System.out.println("Digite o segundo número: ");
                    double num2 = scanner.nextDouble();

                    System.out.println("Resultado: " + (num1 - num2));
                    break;
                }
                case "3": {
                    System.out.println("Digite o primeiro número: ");
                    double num1 = scanner.nextDouble();

                    System.out.println("Digite o segundo número: ");
                    double num2 = scanner.nextDouble();

                    System.out.println("Resultado: " + (num1 * num2));
                    break;
                }
                case "4": {
                    System.out.println("Digite o primeiro número: ");
                    double num1 = scanner.nextDouble();

                    System.out.println("Digite o segundo número: ");
                    double num2 = scanner.nextDouble();

                    if (num2 == 0){
                        System.out.println("Erro: divisão por zero!");
                    } else {
                        System.out.println("Resultado: " + (num1 / num2));
                    }
                    break;
                }
                case "0": {
                    System.out.println("Encerrando...");
                    sair = true;
                    break;
                }
                default:
                    System.out.println("Opção inválida! ");

            }
        }
        scanner.close();
    }


    private static void exibirMenu() {
        System.out.println("\n---CALCULADORA---");
        System.out.println("Selecione a operação desejada: ");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.println("0 - Sair");
    }

}