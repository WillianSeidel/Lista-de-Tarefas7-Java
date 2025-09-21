package exercicio08;

import java.math.BigDecimal;

public class CalculadoraFreteRetiradaNaLoja implements CalculadoraFrete {

    @Override
    public BigDecimal calcular(Pedido pedido) {
        System.out.println("Cálculo para retirada na loja. Frete grátis.");
        return BigDecimal.ZERO;
    }
}
