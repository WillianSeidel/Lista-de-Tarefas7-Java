package exercicio03;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Willian", new BigDecimal("7000"));
        Funcionario desenvolvedor = new Desenvolvedor("Roberto", new BigDecimal("4000"));

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(gerente);
        funcionarios.add(desenvolvedor);

        for(Funcionario funcionario : funcionarios) {
            System.out.println("Funcionário: " + funcionario.getNome());
            System.out.println("Salário: " + funcionario.getSalario());
            System.out.println("Bônus: " + funcionario.calcularBonus());
            System.out.println("=========");
        }
    }
}
