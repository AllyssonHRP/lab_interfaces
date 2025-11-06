package org.Interface.Ex4;

import javax.xml.transform.Source;

public class Processador {

    public void processar(LeitorArquivo leitor, String caminho){
        System.out.println("\n🔍 Processando arquivo no formato " + leitor.getFormato() + "...");
        leitor.lerArquivo(caminho);
        System.out.println("✅ Leitura concluída com sucesso!\n");
    }
}
