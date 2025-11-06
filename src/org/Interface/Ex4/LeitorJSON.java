package org.Interface.Ex4;

import javax.xml.transform.Source;

public class LeitorJSON implements LeitorArquivo{

    @Override
    public void lerArquivo(String caminhoArquivo){
        System.out.println("💾 Lendo Arquivo JSON " + caminhoArquivo);
        System.out.println("Conteudo simulado:");
        System.out.println("{");
        System.out.println(" \"usuario\": \"Maria\",");
        System.out.println(" \"idade\": 27,");
        System.out.println(" \"ciadde\": \"Recife\"");
        System.out.println("}");
    }

    @Override
    public String getFormato(){
        return "JSON";
    }
}
