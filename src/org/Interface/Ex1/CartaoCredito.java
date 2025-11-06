package org.Interface.Ex1;

public class CartaoCredito implements MetodoPagamento {

    private double verificacaoLimite;

    public CartaoCredito(double verificacaoLimite) {
        this.verificacaoLimite = verificacaoLimite;
    }

    @Override

    public boolean pagar(double valor) {
        if (valor <= verificacaoLimite) {
            verificacaoLimite -= valor;
            System.out.println("Pagamento de R$: " + valor + "realizado com sucesso no cartão de credito.");
            return true;
        } else {
            System.out.println("Pagamento recusado: Limite Indisponível.");
            return false;
        }
    }

    @Override

    public String getNome() {
        return "Cartao de Crédito";
    }
}