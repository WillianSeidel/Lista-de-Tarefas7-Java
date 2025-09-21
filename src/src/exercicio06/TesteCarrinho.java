package exercicio06;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TesteCarrinho {
    public static void main(String[] args) {

        System.out.println("--- Cenário 1: Adicionando itens ---");

        Produto livro = new Produto("Livro Clean Code", new Dinheiro(new BigDecimal("150.00"), Moeda.BRL));
        Produto teclado = new Produto("Teclado Mecânico", new Dinheiro(new BigDecimal("300.50"), Moeda.BRL));

        Carrinho carrinhoInicial = new Carrinho();
        System.out.println("Carrinho inicial: " + carrinhoInicial.getItens().size() + " itens.");

        Carrinho carrinhoComLivro = carrinhoInicial.adicionarItem(livro, 1);
        System.out.println("Adicionado 'Livro Clean Code'. Itens: " + carrinhoComLivro.getItens().size());

        Carrinho carrinhoComLivroETeclado = carrinhoComLivro.adicionarItem(teclado, 2);
        System.out.println("Adicionado 'Teclado Mecânico'. Itens: " + carrinhoComLivroETeclado.getItens().size());

        Dinheiro total1 = carrinhoComLivroETeclado.calcularTotal();
        System.out.println("Total do carrinho: " + total1.getValor());

        System.out.println("\n--- Cenário 2: Aplicando cupom ---");

        Carrinho carrinhoComCupom = carrinhoComLivroETeclado.aplicarCupom(new BigDecimal("0.20"));

        Dinheiro total2 = carrinhoComCupom.calcularTotal();
        System.out.println("Total após cupom de 20%: " + total2.getValor());

        System.out.println("Total do carrinho original (sem cupom): " + carrinhoComLivroETeclado.calcularTotal().getValor());

        System.out.println("\n--- Cenário 3: Removendo item ---");

        Carrinho carrinhoSemLivro = carrinhoComCupom.removerItem(livro);

        Dinheiro total3 = carrinhoSemLivro.calcularTotal();
        System.out.println("Total após remover o livro: " + total3.getValor());

        System.out.println("Quantidade de itens no carrinho sem o livro: " + carrinhoSemLivro.getItens().size());
        System.out.println("Quantidade de itens no carrinho original (com livro): " + carrinhoComCupom.getItens().size());
    }
}
