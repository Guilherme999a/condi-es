
import java.util.Scanner;

public class atv10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o valor total da compra: R$ ");
        double valorCompra = scanner.nextDouble();
        double desconto = 0;

        if (valorCompra > 500) {
            desconto = 0.20;
        } else if (valorCompra >= 200) {
            desconto = 0.10;
        } else if (valorCompra >= 100) {
            desconto = 0.05;
        }

        double valorDesconto = valorCompra * desconto;
        double valorFinal = valorCompra - valorDesconto;

        System.out.printf("Valor original: R$ %.2f%n", valorCompra);
        System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
        System.out.printf("Valor descontado: R$ %.2f%n", valorDesconto);
        System.out.printf("Valor final: R$ %.2f%n", valorFinal);
    }
}
