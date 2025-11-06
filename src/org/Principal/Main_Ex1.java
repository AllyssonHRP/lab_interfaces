package org.Principal;

import org.Interface.Ex1.*;

public class Main_Ex1 {
    public static void main(String[] args) {

        LojaVirtual loja = new LojaVirtual();

        MetodoPagamento cartao = new CartaoCredito(500.0);
        MetodoPagamento paypal = new Paypal("usario@gmail.com", "1234");
        MetodoPagamento boleto = new Boleto();

        loja.processarCompra(120.0, cartao);
        loja.processarCompra(75.0, paypal);
        loja.processarCompra(200.0, boleto);

        //teste de limite excedido

        loja.processarCompra(400.0, cartao);
    }
}