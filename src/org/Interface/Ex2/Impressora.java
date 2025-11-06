package org.Interface.Ex2;

public class Impressora implements DispositivoConectavel{

    private String nome;

    public Impressora(String nome) {
        this.nome = nome;
    }

    @Override
    public void conectar(){
        System.out.println("Impressora \"" + nome + "\" conectado.");
    }

    @Override
    public void desconectar(){
        System.out.println("Impressora \"" + nome + "\" desconectado.");
    }

    @Override
    public String getNome(){
        return nome;
    }
}
