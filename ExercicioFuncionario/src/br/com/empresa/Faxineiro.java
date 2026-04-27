package br.com.empresa;

public class Faxineiro implements Funcionario {
    private String nome;
    private double salario;

    public Faxineiro(String nome, double salario) {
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
        System.out.println(nome + " solicitou material de limpeza.");
    }

    // Método específico Faxineiro
    public void limparArea(String area) {
        System.out.println(nome + " limpou a área: " + area);
    }
}