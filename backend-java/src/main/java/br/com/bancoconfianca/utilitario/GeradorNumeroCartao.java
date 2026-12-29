package br.com.bancoconfianca.utilitario;

import java.util.Random;

public class GeradorNumeroCartao {

    // Método que não recebe nenhum parâmetro e devolve o número do cartão como String (16 dígitos)
    public static String gerar() {
        Random random = new Random();             // cria o "sorteador" de números
        StringBuilder numero = new StringBuilder(); // "rascunho" onde vamos colando cada dígito

        // Repete 16 vezes (i = 0 até i = 15)
        for (int i = 0; i < 16; i++) {
            int digito = random.nextInt(10);      // sorteia um dígito de 0 a 9
            numero.append(digito);                // cola esse dígito no final do rascunho
        }

        // Transforma o rascunho (StringBuilder) em uma String e devolve
        return numero.toString();
    }
}