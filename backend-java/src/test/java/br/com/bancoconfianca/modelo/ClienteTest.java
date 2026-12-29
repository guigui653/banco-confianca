package br.com.bancoconfianca.modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest {

    @Test
    void deveCriarClienteComDadosCorretos() {
        Cliente cliente = new Cliente(
                "Ana",
                "11144477735",
                LocalDate.of(2000, 1, 15),
                "ana@email.com",
                "11999998888",
                "senha123",
                "123456"
        );

        assertEquals("Ana", cliente.getNome());
        assertEquals("11144477735", cliente.getCpf());
        assertEquals("ana@email.com", cliente.getEmail());
    }
}