package br.com.bancoconfianca.validacao;

public class ValidadorSenhaApp {
    // Recebe a senha do app e a senha do cartão; devolve true se a senha do app cumprir todas as regras
    public static boolean isValida(String senhaApp, String senhaCartao){

        // Regra 1: precisa ter no mínimo 8 caracteres
        if (senhaApp.length() < 8) {
            return false;
        }
        // Regra 2: não pode ser igual à senha do cartão (em Java, String se compara com .equals())
        if (senhaApp.equals(senhaCartao)) {
            return false;
        }

        // Regra 3: precisa ter pelo menos 1 letra E 1 número
        boolean temLetra = false;
        boolean temNumero = false;

        // Percorre cada caractere da senha, um por um
        for (int i = 0; i < senhaApp.length(); i++) {
            char c = senhaApp.charAt(i);
            if (Character.isLetter(c)) {
                temLetra = true;  // encontrou pelo menos uma letra
            }
            if (Character.isDigit(c)) {
                temNumero = true; // encontrou pelo menos um número
            }
        }

        // '&&' significa "E": só retorna true se achou letra E número
        return temLetra && temNumero;



    }
}
