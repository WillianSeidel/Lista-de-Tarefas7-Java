package exercicio08;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Cenário 1: Frete inicial com PAC ---");
        Pedido pedido1 = new Pedido("80000-000", new BigDecimal("120.00"), new CalculadoraFretePac());

        BigDecimal fretePac = pedido1.calcularFrete();
        System.out.println("O frete para o pedido 1 é: R$" + fretePac);

        System.out.println("\n--- Cenário 2: Trocando para SEDEX ---");
        pedido1.setCalculadoraFrete(new CalculadoraFreteSedex());

        BigDecimal freteSedex = pedido1.calcularFrete();
        System.out.println("O frete após a troca para Sedex é: R$" + freteSedex);

        System.out.println("\n--- Cenário 3: Frete Grátis com Lambda (acima de R$200) ---");
        Pedido pedido2 = new Pedido("80000-000", new BigDecimal("250.00"), new CalculadoraFretePac());

        CalculadoraFrete freteGratisPromocional = (pedido) -> {
            System.out.println("Verificando promoção de frete grátis...");
            if (pedido.getValorTotal().compareTo(new BigDecimal("200.00")) > 0) {
                return BigDecimal.ZERO;
            } else {
                return new BigDecimal("30.00"); // Frete padrão se não houver promoção
            }
        };

        pedido2.setCalculadoraFrete(freteGratisPromocional);

        BigDecimal fretePromocional = pedido2.calcularFrete();
        System.out.println("O frete promocional para o pedido 2 é: R$" + fretePromocional);

        // Cenário 4: Pedido com valor abaixo da promoção
        System.out.println("\n--- Cenário 4: Pedido abaixo do valor promocional ---");
        Pedido pedido3 = new Pedido("80000-000", new BigDecimal("150.00"), freteGratisPromocional);

        BigDecimal freteComum = pedido3.calcularFrete();
        System.out.println("O frete para o pedido 3 é: R$" + freteComum);
    }
}
