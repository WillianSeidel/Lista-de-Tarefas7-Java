package exercicio08;

import java.math.BigDecimal;

public class CalculadoraFreteSedex implements CalculadoraFrete {

    private static final BigDecimal PRECO_REGIONAL = new BigDecimal("55.00");

    @Override
    public BigDecimal calcular(Pedido pedido) {
        if (pedido.getCepDestino().isEmpty()) {
            throw new IllegalArgumentException("CEP de destino não pode ser vazio.");
        }
        System.out.println("Calculando frete via Sedex...");
        return PRECO_REGIONAL;
    }
}