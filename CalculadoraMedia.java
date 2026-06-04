import java.util.Scanner;

public class CalculadoraMedia {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("\n=== CALCULADORA DE MÉDIA ===\n");
        
        System.out.println("Digite o nome do aluno: ");
        String nome = teclado.nextLine();

        System.out.println("\nDigite a nota do 1º Bimeste: ");
        double nota1 = teclado.nextDouble();
        System.out.println("\nDigite a nota do 2º Bimeste: ");
        double nota2 = teclado.nextDouble();
        System.out.println("\nDigite a nota do 3º Bimeste: ");
        double nota3 = teclado.nextDouble();
        System.out.println("\nDigite a nota do 4º Bimeste: ");
        double nota4 = teclado.nextDouble();

        double somaNotas = nota1 + nota2 + nota3 + nota4;
        double mediaNotas = somaNotas / 4;

        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("=========================================");
        System.out.printf("A média final do aluno %s é: %.2f%n", nome, mediaNotas);
        System.out.println("=========================================");

        teclado.close();

    }
}
