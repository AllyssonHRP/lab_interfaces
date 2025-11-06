package org.Interface.Ex4;

public class LeitorCSV implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo){
        System.out.println("📊 Lendo Arquivo CSV: " + caminhoArquivo);
        System.out.println("Colunas: Nome, Idade, Cidade");
        System.out.println("Linha 1: Ana, 23, São Paulo");
        System.out.println("Linha 2: João, 25, Goiânia");
    }

    @Override
    public String getFormato(){
        return "CSV";
    }
}