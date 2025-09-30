import java.util.Scanner;

public class OperacoesMatematicas {
    public static void main(String[] args) {
        // Criação do scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Leitura dos dois números inteiros
        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        // Realizando as operações
        int subtracao = num1 - num2;
        int multiplicacao = num1 * num2;

        // Verificando se o divisor é zero para evitar divisão por zero
        if (num2 != 0) {
            double divisao = (double) num1 / num2;
            System.out.println("A divisão do primeiro pelo segundo número é: " + divisao);
        } else {
            System.out.println("Não é possível dividir por zero.");
        }

        // Imprimindo os resultados das operações
        System.out.println("A subtração do primeiro pelo segundo número é: " + subtracao);
        System.out.println("A multiplicação do primeiro pelo segundo número é: " + multiplicacao);

        // Fechando o scanner
        scanner.close();
    }
}
