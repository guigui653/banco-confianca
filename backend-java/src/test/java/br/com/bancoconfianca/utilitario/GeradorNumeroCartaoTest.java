package br.com.bancoconfianca.utilitario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GeradorNumeroCartaoTest {
    @Test
    void deveGerarNumeroCom16Cartao() {
        String numero = GeradorNumeroCartao.gerar();
        assertEquals(16, numero.length());

    }
    @Test
    void deveGerarApenasDigitos() {
        String numero = GeradorNumeroCartao.gerar();

        for (int i = 0; i < numero.length(); i++) {
            assertTrue(Character.isDigit(numero.charAt(i)));
        }
    }

}
