package br.com.empresa;

public class Vendedor implements Funcionario {
    private String nome;
    private double salario;

    public Vendedor(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public String getNome() { return nome; }

    @Override
    public double getSalario() { return salario; }

    @Override
    public void baterPonto() {
        System.out.println(nome + " bateu o ponto.");
    }

    @Override
    public void solicitarMaterial() {
        System.out.println(nome + " solicitou material.");
    }

    // Método específico do Vendedor
    public void realizarVenda(double valor) {
        System.out.println(nome + " realizou uma venda de R$ " + valor);
    }
}