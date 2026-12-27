package br.com.bancoconfianca;

public class ValidadorSenhaApp {
    public static boolean isValida(String senhaApp, String senhaCartao){

        if (senhaApp.length() < 8) {
            return false;
        }
        if (senhaApp.equals(senhaCartao)) {
            return false;
        }
        boolean temLetra = false;
        boolean temNumero = false;

        for (int i = 0; i < senhaApp.length(); i++) {
            char c = senhaApp.charAt(i);
            if (Character.isLetter(c)) {
                temLetra = true;
            }
            if (Character.isDigit(c)) {
                temNumero = true;
            }
        }

        return temLetra && temNumero;



    }
}
