package org.Interface.Ex1;

public class Paypal implements MetodoPagamento {

    private String emailUsuario;
    private String senha;

    public Paypal(String emailUsuario, String senha) {
        this.emailUsuario = emailUsuario;
        this.senha = senha;
    }

    @Override

    public boolean pagar(double valor) {
        System.out.println("Autentificando usuário do PayPal: " + emailUsuario + "....");
        boolean autenticado = senha.equals("1234");
        if (autenticado) {
            System.out.println("Pagamento de R$: " + valor + "processado via PayPal.");
            return true;
        } else {
            System.out.println("Falha na autenticação do PayPal");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "PayPal";
    }
}