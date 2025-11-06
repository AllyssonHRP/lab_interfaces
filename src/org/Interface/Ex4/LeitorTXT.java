package org.Interface.Ex4;

public class LeitorTXT implements LeitorArquivo{
    @Override
    public void lerArquivo(String caminhoArquivo){
        System.out.println("📝 Lendo Arquivo TXT: " +caminhoArquivo);
        System.out.println("Conteudo simulado: Bem-vindo ao Leitor de Arquivos TXT");
    }

    @Override
    public String getFormato(){
        return "TXT";
    }
}
