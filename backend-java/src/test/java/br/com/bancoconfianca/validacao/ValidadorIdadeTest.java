package br.com.bancoconfianca.validacao;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.LocalDate;

public class ValidadorIdadeTest {
    @Test
    void deveAceitarQuemFaz18AnosHoje() {
        assertTrue(ValidadorIdade.isMaiorDeIdade(LocalDate.now().minusYears(18)));
    }

    @Test
    void naoDeveAceitarQuemFaz18AnosAmanha() {
        assertFalse(ValidadorIdade.isMaiorDeIdade(LocalDate.now().minusYears(18).plusDays(1)));
    }


}
