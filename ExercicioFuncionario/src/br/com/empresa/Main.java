
package br.com.empresa;

public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 5000.0);
        Vendedor v = new Vendedor("Ana", 2500.0);
        Faxineiro f = new Faxineiro("João", 1800.0);

        // interface
        g.baterPonto();
        v.baterPonto();
        f.baterPonto();

        g.solicitarMaterial();
        v.solicitarMaterial();
        f.solicitarMaterial();

        // Métodos específicos
        g.fecharCaixa();
        v.realizarVenda(350.00);
        f.limparArea("Recepção");
    }
}