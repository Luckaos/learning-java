public class GerenciadorContratos {
    public static void main(String[] args) {
        String nomeDesenvolvedor = "Lucas Rodolfo";
        int anosXP = 1;
        double valorHora = 85.50;
        boolean possuiCertificacao = false;

        int horasTrabalhadasMes = 160;
        double salarioBruto = valorHora * horasTrabalhadasMes;

        System.out.println("=== RELATÓRIO DO CONTRATO DE DEV ===");
        System.out.println("Desenvolvedor: " + nomeDesenvolvedor);
        System.out.println("Tempo de mercado: " + anosXP);
        System.out.printf("Valor cobrado por hora: R$ %.2f%n", valorHora);
        System.out.println("Possui certificação ativa? " + (possuiCertificacao ? "Sim" : "Não"));
        System.out.println("------------------------------------");
        System.out.printf("Salário Estimado no mês (" + horasTrabalhadasMes +"h): R$ %.2f%n", salarioBruto);
        System.out.println("====================================");
    }
}
