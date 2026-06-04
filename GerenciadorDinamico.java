import java.util.Scanner;

public class GerenciadorDinamico {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== CADASTRO DE NOVO CONTRATO ===");
        
        System.out.println("Digite o nome do desenvolvedor: ");
        String nome = teclado.nextLine();

        System.out.println("Digite as horas trabalhadas no mês: ");
        int horas = teclado.nextInt();

        System.out.println("Digite o valor da hora: RS");
        double valorHora = teclado.nextDouble();

        double salarioTotal = valorHora * horas;

        System.out.println("\n\n=== RELATÓRIO GERADO INTERATIVAMENTE ===");
        System.out.println("Dev: " + nome);
        System.out.printf("Carga horária: %d horas%n", horas);
        System.out.printf("Valor/Hora: R$ %.2f%n", valorHora);
        System.out.printf("Total a receber: R$ %.2f%n", salarioTotal);
        System.out.println("========================================");

        teclado.close();
    }
}
