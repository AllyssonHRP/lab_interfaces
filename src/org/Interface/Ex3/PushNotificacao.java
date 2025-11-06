package org.Interface.Ex3;

public class PushNotificacao implements Notificavel{

    private String nomeApp;

    public PushNotificacao(String nomeApp) {
        this.nomeApp = nomeApp;
    }

    @Override
    public void enviarNotificacao(String mensagem){
        System.out.println("🔔 Enviando notificação push via app " + nomeApp + ": " + mensagem);
    }
}
