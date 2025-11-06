package org.Interface.Ex3;

public class SMSNotificacao implements Notificavel {

    private String numeroTelefone;

    public SMSNotificacao(String numeroTelefone){
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviarNotificacao(String mensagem){
        System.out.println("📲 Enviando SMS para " + numeroTelefone + ": " + mensagem);
    }
}
