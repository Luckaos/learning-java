public class CalculadoraRendimento {
    public static void main(String[] args) {
        
        double saldo = 1000.00 ;
        double taxa = 0.12 ;
        double saldofinal ;

        saldofinal = saldo + (saldo * taxa);

        System.out.println("----- Rendimento após um ano -----");
        System.out.println("O Saldo inicial era de R$" + saldo);
        System.out.println("A taxa anual é de: " + taxa);
        System.out.println("Seu saldo final após um ano é de R$" + saldofinal);
        System.out.println("----------------------------------");
    }
}
