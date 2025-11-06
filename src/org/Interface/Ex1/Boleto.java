package org.Interface.Ex1;

public class Boleto implements MetodoPagamento {

    private String codigoBarras;
    private boolean pago;

    public Boleto() {
        this.codigoBarras = "203.245.612";
        this.pago = false;
    }

    @Override
    public boolean pagar(double valor) {
        System.out.println("Gerando Boleto: " + codigoBarras + "...");
        System.out.println("Valor: " + valor + " - Status: Pendente de Pagamento");
        this.pago = false;
        return true;
    }

    @Override
    public String getNome() {
        return "Boleto Bancário";
    }
}