import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean sair = false;

        while (!sair){
            exibirMenu();
            String opcao = scanner.next();
        }

    }

    private static void exibirMenu() {
        System.out.println("---CALCULADORA---");
        System.out.println("Selecione a operação desejada: ");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.println("0 - Sair");
    }

}