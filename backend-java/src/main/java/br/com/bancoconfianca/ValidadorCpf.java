package br.com.bancoconfianca;

public class ValidadorCpf {

    public static boolean isValido(String cpf) {
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        if (cpfLimpo.length() != 11) {
            return false;
        }

        if (cpfLimpo.chars().distinct().count() == 1) {
            return false;
        }

        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cpfLimpo.charAt(i));
            int peso = 10 - i;
            soma1 += digito * peso;
        }

        int resto1 = soma1 % 11;
        int digitoCalculado1;
        if (resto1 < 2) {
            digitoCalculado1 = 0;
        } else {
            digitoCalculado1 = 11 - resto1;
        }

        int soma2 = 0;
        for (int i = 0; i < 10; i++) {
            int digito = Character.getNumericValue(cpfLimpo.charAt(i));
            int peso = 11 - i;
            soma2 += digito * peso;
        }

        int resto2 = soma2 % 11;
        int digitoCalculado2;
        if (resto2 < 2) {
            digitoCalculado2 = 0;
        } else {
            digitoCalculado2 = 11 - resto2;
        }

        return digitoCalculado1 == Character.getNumericValue(cpfLimpo.charAt(9))
                && digitoCalculado2 == Character.getNumericValue(cpfLimpo.charAt(10));


    }
}