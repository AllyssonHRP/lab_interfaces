package org.Interface.Ex3;

public class GerenciadorNotificacoes {

    public void enviar(Notificavel canal, String mensagem){
        System.out.println("\nEnviando notificação atraves " + canal.getClass().getSimpleName() + "...");
        canal.enviarNotificacao(mensagem);
    }

}
