package br.com.bancoconfianca.validacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadorSenhaAppTest {

    @Test
    void deveAceitarSenhaValida() {
        assertTrue(ValidadorSenhaApp.isValida("abc12345", "1234"));
    }

    @Test
    void deveRejeitarSenhaCurta() {
        assertFalse(ValidadorSenhaApp.isValida("abc123", "1234"));
    }

    @Test
    void deveRejeitarSenhaSoComLetras() {
        assertFalse(ValidadorSenhaApp.isValida("abcdefgh", "1234"));
    }

    @Test
    void deveRejeitarSenhaSoComNumeros() {
        assertFalse(ValidadorSenhaApp.isValida("12345678", "1234"));
    }

    @Test
    void deveRejeitarSenhaIgualADoCartao() {
        assertFalse(ValidadorSenhaApp.isValida("12345678", "12345678"));
    }
}