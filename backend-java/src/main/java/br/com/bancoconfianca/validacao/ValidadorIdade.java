package br.com.bancoconfianca.validacao;

import java.time.LocalDate;
import java.time.Period;

public class ValidadorIdade {
    // Recebe uma data de nascimento (LocalDate) e devolve true se a pessoa tiver 18 anos ou mais
    public static boolean isMaiorDeIdade(LocalDate dataNascimento) {
        // Calcula o tempo (anos, meses e dias) entre a data de nascimento e a data de hoje
        Period periodo = Period.between(dataNascimento, LocalDate.now());
        // Extrai apenas os anos completos desse período
        int idade = periodo.getYears();
        // Retorna true se idade for maior ou igual a 18; senão, false
        return idade >= 18;
    }
}