package org.Principal;

import org.Interface.Ex4.*;

public class Main_Ex4 {
    public static void main(String[] args) {

        Processador processador = new Processador();

        LeitorArquivo leitortxt = new LeitorTXT();
        LeitorArquivo leitorcsv = new LeitorCSV();
        LeitorArquivo leitorjson = new LeitorJSON();

        processador.processar(leitortxt, "documento.txt");
        processador.processar(leitorcsv, "dados.csv");
        processador.processar(leitorjson, "usuario.json");
    }
}
