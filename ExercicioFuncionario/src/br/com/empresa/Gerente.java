package br.com.empresa;

public class Gerente implements Funcionario {
    private String nome;
    private double salario;

    public Gerente(String nome, double salario) {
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

    
    //metodo especifico gerente
    public void fecharCaixa() {
        System.out.println(nome + " fechou o caixa.");
    }
}