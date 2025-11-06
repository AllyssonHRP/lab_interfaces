package org.Interface.Ex2;

public class Computador {

    public void conectarDispositivo(DispositivoConectavel dispositivo){
        System.out.println("\nConectando Dispositivo: " + dispositivo.getNome() + "...");
        dispositivo.conectar();
    }

    public void desconectarDispositivo(DispositivoConectavel dispositivo){
        System.out.println("\nDesconectando Dispositivo: " + dispositivo.getNome() + "...");
        dispositivo.desconectar();
    }
}
