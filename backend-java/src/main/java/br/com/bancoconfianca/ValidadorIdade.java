package br.com.bancoconfianca;

import java.time.LocalDate;
import java.time.Period;

public class ValidadorIdade {
    public static boolean isMaiorDeIdade(LocalDate dataNascimento) {
        // ainda vazio
        Period periodo = Period.between(dataNascimento, LocalDate.now());
        int idade = periodo.getYears();
        return idade >= 18;
    }
}