package org.Interface.Ex3;

public class EmailNotificacao implements  Notificavel {

    private String enderecoEmail;

    public EmailNotificacao(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviarNotificacao(String mensagem){
        System.out.println("📩 Enviando e-mail para " + enderecoEmail + ": " + mensagem);
    }

}
