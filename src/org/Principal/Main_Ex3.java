package org.Principal;

import org.Interface.Ex3.*;

public class Main_Ex3 {
    public static void main(String[] args) {

        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();

        Notificavel email = new EmailNotificacao("usuario@gmail.com");
        Notificavel sms = new SMSNotificacao("+55 (62) 9 9344-1710");
        Notificavel push = new PushNotificacao("MeuApp");

        gerenciador.enviar(email, "Seu pedido foi comfirmado! ");
        gerenciador.enviar(sms, "Seu código de verificação é 4559. ");
        gerenciador.enviar(push, "Você tem uma nova mensagem no aplicativo.");

    }
}
