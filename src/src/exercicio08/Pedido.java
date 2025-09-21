package exercicio08;

import java.math.BigDecimal;
import java.util.List;

public class Pedido {
    private String cepDestino;
    private BigDecimal valorTotal;
    private CalculadoraFrete calculadoraFrete;

    public Pedido(String cepDestino, BigDecimal valorTotal, CalculadoraFrete calculadoraFrete) {
        this.cepDestino = cepDestino;
        this.valorTotal = valorTotal;
        this.calculadoraFrete = calculadoraFrete;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getCepDestino() {
        return cepDestino;
    }

    // Método para calcular o frete usando a estratégia atual
    public BigDecimal calcularFrete() {
        return calculadoraFrete.calcular(this);
    }

    // Método para trocar a estratégia em tempo de execução
    public void setCalculadoraFrete(CalculadoraFrete novaEstrategia) {
        this.calculadoraFrete = novaEstrategia;
    }
}
