package br.com.bancoconfianca.validacao;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ValidadorSenhaCartao {

    public static boolean isValida(String senhaCartao, LocalDate dataNascimento) {

        // Regra 1: precisa ter exatamente 6 caracteres
        if (senhaCartao.length() != 6) {
            return false;
        }

        // Regra 1 (continuação): todos os caracteres precisam ser números (0 a 9)
        for (int i = 0; i < senhaCartao.length(); i++) {
            // O '!' significa "NÃO" -> se NÃO for dígito, rejeita
            if (!Character.isDigit(senhaCartao.charAt(i))) {
                return false;
            }
        }

        // Regra 2: não pode ter todos os dígitos iguais (ex.: "111111")
        // Conta quantos caracteres diferentes existem; se for só 1, todos são iguais
        if (senhaCartao.chars().distinct().count() == 1) {
            return false;
        }

        // Regra 3: não pode ser sequência crescente ("123456") nem decrescente ("654321")
        // Começamos assumindo que é sequência; se algum par quebrar o padrão, vira false
        boolean ehCrescente = true;
        boolean ehDecrescente = true;

        for (int i = 1; i < senhaCartao.length(); i++) {
            // Converte o caractere atual e o anterior para número inteiro
            int atual = Character.getNumericValue(senhaCartao.charAt(i));
            int anterior = Character.getNumericValue(senhaCartao.charAt(i - 1));

            // Se não for "anterior + 1", não é sequência crescente
            if (atual != anterior + 1) {
                ehCrescente = false;
            }
            // Se não for "anterior - 1", não é sequência decrescente
            if (atual != anterior - 1) {
                ehDecrescente = false;
            }
        }

        // O '||' significa "OU" -> se for crescente OU decrescente, rejeita
        if (ehCrescente || ehDecrescente) {
            return false;
        }

        // Regra 4: não pode ser a data de nascimento no formato ddMMyy (ex.: 15/03/2000 -> "150300")
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("ddMMyy");
        String dataFormatada = dataNascimento.format(formato);

        // Em Java, String se compara com .equals(), nunca com ==
        if (senhaCartao.equals(dataFormatada)) {
            return false;
        }

        // Se passou por todas as regras sem retornar false, a senha é válida!
        return true;
    }
}