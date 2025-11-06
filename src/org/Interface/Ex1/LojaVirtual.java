package org.Interface.Ex1;

public class LojaVirtual{

    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("\nProcessando Compra de R$: " + valor + " via " + metodo.getNome() + "...");
        boolean sucesso = metodo.pagar(valor);

        if (sucesso) {
            System.out.println("✅ Compra concluída com sucesso usando " + metodo.getNome() + ".\n");
        } else {
            System.out.println("❎ Falha ao processar pagamento usando " + metodo.getNome() + ".\n");
        }
    }
}
