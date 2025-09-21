package exercicio08;

import java.math.BigDecimal;

public class CalculadoraFretePac implements CalculadoraFrete {

    private static final BigDecimal PRECO_REGIONAL = new BigDecimal("25.00");

    @Override
    public BigDecimal calcular(Pedido pedido) {
        if (pedido.getCepDestino().isEmpty()) {
            throw new IllegalArgumentException("CEP de destino não pode ser vazio.");
        }
        System.out.println("Calculando frete via PAC...");
        return PRECO_REGIONAL;
    }
}
