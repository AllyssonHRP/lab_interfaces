package org.Interface.Ex2;

public class Mouse implements DispositivoConectavel{

    private String nome;

    public Mouse(String nome) {
        this.nome = nome;
    }

    @Override
    public void conectar(){
        System.out.println("Mouse \"" + nome + "\" conectado.");
    }

    @Override
    public void desconectar(){
        System.out.println("Mouse \"" + nome + "\" desconectado.");
    }

    @Override
    public String getNome(){
        return nome;
    }
}
