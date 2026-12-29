package br.com.bancoconfianca.validacao;

public class ValidadorCpf {

    // Recebe um CPF como texto (com ou sem pontos e traço) e devolve true (válido) ou false (inválido)
    public static boolean isValido(String cpf) {
        // Remove tudo que NÃO for número (0 a 9). Ex.: "111.444.777-35" vira "11144477735"
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        // Fail fast: se não tiver exatamente 11 dígitos, já rejeita na hora
        if (cpfLimpo.length() != 11) {
            return false;
        }

        // Conta quantos dígitos diferentes existem; se só tiver 1 (ex.: "11111111111"), é inválido
        if (cpfLimpo.chars().distinct().count() == 1) {
            return false;
        }

        // --- Cálculo do 1º dígito verificador (usa os 9 primeiros dígitos, pesos de 10 até 2) ---
        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            int digito = Character.getNumericValue(cpfLimpo.charAt(i)); // transforma o caractere '1' no número 1
            int peso = 10 - i;                                          // i=0 -> peso 10, i=1 -> peso 9 ... i=8 -> peso 2
            soma1 += digito * peso;                                     // acumula na soma1
        }

        // '%' pega o resto da divisão por 11. Regra da Receita: resto < 2 -> dígito 0; senão -> 11 - resto
        int resto1 = soma1 % 11;
        int digitoCalculado1;
        if (resto1 < 2) {
            digitoCalculado1 = 0;
        } else {
            digitoCalculado1 = 11 - resto1;
        }

        // --- Cálculo do 2º dígito verificador (usa os 10 primeiros dígitos, pesos de 11 até 2) ---
        int soma2 = 0;
        for (int i = 0; i < 10; i++) {
            int digito = Character.getNumericValue(cpfLimpo.charAt(i));
            int peso = 11 - i;                                          // i=0 -> peso 11 ... i=9 -> peso 2
            soma2 += digito * peso;
        }

        int resto2 = soma2 % 11;
        int digitoCalculado2;
        if (resto2 < 2) {
            digitoCalculado2 = 0;
        } else {
            digitoCalculado2 = 11 - resto2;
        }

        // '&&' significa "E": só é válido se os dois dígitos calculados baterem com o 10º (índice 9) e o 11º (índice 10)
        return digitoCalculado1 == Character.getNumericValue(cpfLimpo.charAt(9))
                && digitoCalculado2 == Character.getNumericValue(cpfLimpo.charAt(10));


    }
}