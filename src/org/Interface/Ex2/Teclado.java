package org.Interface.Ex2;

public class Teclado implements DispositivoConectavel {

    private String nome;

    public Teclado(String nome) {
        this.nome = nome;
    }

    @Override
    public void conectar(){
        System.out.println("Teclado \"" + nome + "\" conectado.");
    }

    @Override
    public void desconectar(){
        System.out.println("Teclado \"" + nome + "\" desconectado.");
    }

    @Override
    public String getNome(){
        return nome;
    }
}
