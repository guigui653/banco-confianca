package br.com.bancoconfianca.utilitario;

import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraCedulasTest {

    @Test
    void deveCalcularCedulasParaR230() {
        Map<Integer, Integer> resultado = CalculadoraCedulas.calcular(230);

        assertEquals(2, resultado.get(100)); // 2 notas de 100 = 200
        assertEquals(0, resultado.get(50));  // nenhuma de 50
        assertEquals(1, resultado.get(20));  // 1 nota de 20
        assertEquals(1, resultado.get(10));  // 1 nota de 10 (total: 200+20+10=230)
    }

    @Test
    void deveCalcularCedulasParaR80() {
        Map<Integer, Integer> resultado = CalculadoraCedulas.calcular(80);

        assertEquals(0, resultado.get(100)); // nenhuma de 100
        assertEquals(1, resultado.get(50));  // 1 nota de 50
        assertEquals(1, resultado.get(20));  // 1 nota de 20
        assertEquals(1, resultado.get(10));  // 1 nota de 10 (total: 50+20+10=80)
    }
}