package org.Principal;

import org.Interface.Ex2.*;

public class Main_Ex2 {
    public static void main(String[] args) {

        Computador pc = new Computador();

        DispositivoConectavel teclado = new Teclado("Teclado Mecânico RGB");
        DispositivoConectavel mouse = new Mouse("Mouse Gamer Sem Fio");
        DispositivoConectavel impressora = new Impressora("Impressora HP Laserjet");

        pc.conectarDispositivo(teclado);
        pc.conectarDispositivo(mouse);
        pc.conectarDispositivo(impressora);

        System.out.println("\n --- Desconectando Dispositivos ---");

        pc.desconectarDispositivo(teclado);
        pc.desconectarDispositivo(mouse);
        pc.desconectarDispositivo(impressora);
    }
}
