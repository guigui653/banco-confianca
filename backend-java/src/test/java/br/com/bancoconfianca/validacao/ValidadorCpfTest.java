package br.com.bancoconfianca.validacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
public class ValidadorCpfTest {

    @Test
    void deveValidarCpfComDigitosCorretos(){

        assertTrue(ValidadorCpf.isValido("111.444.777-35"));
    }
    @Test
    void deveRejeitarCpfComDigitoErrado() {
        assertFalse(ValidadorCpf.isValido("111.444.777-34"));
    }
    @Test
    void deveRejeitarCpfComTodosDigitosIguais() {
        assertFalse(ValidadorCpf.isValido("111.111.111-11"));
    }
    @Test
    void deveRejeitarCpfCurto() {
        assertFalse(ValidadorCpf.isValido("123"));
    }
}
