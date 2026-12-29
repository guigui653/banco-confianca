package br.com.bancoconfianca.validacao;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadorSenhaCartaoTest {

    // Data fixa para usar nos testes (15/03/2000 -> "150300")
    private final LocalDate nascimento = LocalDate.of(2000, 3, 15);

    @Test
    void deveAceitarSenhaValida() {
        assertTrue(ValidadorSenhaCartao.isValida("482915", nascimento));
    }

    @Test
    void deveRejeitarSenhaCurta() {
        assertFalse(ValidadorSenhaCartao.isValida("1234", nascimento));
    }

    @Test
    void deveRejeitarSenhaComLetra() {
        assertFalse(ValidadorSenhaCartao.isValida("12a456", nascimento));
    }

    @Test
    void deveRejeitarSenhaComTodosDigitosIguais() {
        assertFalse(ValidadorSenhaCartao.isValida("111111", nascimento));
    }

    @Test
    void deveRejeitarSequenciaCrescente() {
        assertFalse(ValidadorSenhaCartao.isValida("123456", nascimento));
    }

    @Test
    void deveRejeitarSequenciaDecrescente() {
        assertFalse(ValidadorSenhaCartao.isValida("654321", nascimento));
    }

    @Test
    void deveRejeitarDataDeNascimento() {
        assertFalse(ValidadorSenhaCartao.isValida("150300", nascimento));
    }
}