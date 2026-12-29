package br.com.bancoconfianca.modelo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaTest {

    // Método auxiliar para criar uma conta nova com um cliente de exemplo em cada teste
    private Conta criarConta() {
        Cliente cliente = new Cliente(
                "João Silva",
                "111.444.777-35",
                LocalDate.of(2000, 3, 15),
                "joao@email.com",
                "11999999999",
                "abc12345",
                "482915"
        );
        return new Conta(cliente);
    }

    @Test
    void deveDepositarValorValido() {
        Conta conta = criarConta();

        conta.depositar(new BigDecimal("100"));

        // Confere se o saldo ficou exatamente igual a 100
        assertEquals(new BigDecimal("100"), conta.getSaldo());
    }

    @Test
    void deveSacarValorValido() {
        Conta conta = criarConta();
        conta.depositar(new BigDecimal("100"));

        conta.sacar(new BigDecimal("40"));

        // 100 - 40 = 60
        assertEquals(new BigDecimal("60"), conta.getSaldo());
    }

    @Test
    void deveRejeitarDepositoNegativo() {
        Conta conta = criarConta();

        // assertThrows confere se o código dentro da lambda () -> { ... } lança a exceção esperada
        assertThrows(IllegalArgumentException.class, () -> {
            conta.depositar(new BigDecimal("-10"));
        });
    }

    @Test
    void deveRejeitarSaqueMaiorQueSaldo() {
        Conta conta = criarConta();
        conta.depositar(new BigDecimal("50"));

        // Saldo é 50, tentar sacar 100 deve lançar IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(new BigDecimal("100"));
        });
    }
}