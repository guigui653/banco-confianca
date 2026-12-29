package br.com.bancoconfianca.modelo;

import java.math.BigDecimal;


public class Conta {

    // Atributos privados: ninguém de fora altera diretamente
    private Cliente titular;   // associação: guarda o objeto Cliente dono da conta
    private BigDecimal saldo;  // BigDecimal para dinheiro exato (nunca double!)

    // Construtor: toda conta nasce ligada a um Cliente e com saldo zerado (R$ 0,00)
    public Conta(Cliente titular) {
        this.titular = titular;
        this.saldo = BigDecimal.ZERO; // constante pronta do Java para o valor 0
    }

    // Getters: permitem ler os dados sem permitir alterar diretamente
    public Cliente getTitular() {
        return this.titular;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public void depositar(BigDecimal valor) {

        // Regra 1: valor precisa ser maior que zero
        // compareTo devolve: negativo (<), zero (==) ou positivo (>)
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }

        // Regra 2: valor precisa ser inteiro (sem centavos)
        // remainder(BigDecimal.ONE) é o resto da divisão por 1 (ex.: 50.50 % 1 = 0.50)
        // Se o resto for diferente de 0 (!= 0), tem centavos -> rejeita
        if (valor.remainder(BigDecimal.ONE).compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException("O valor deve ser um número inteiro, sem centavos");
        }

        // Regra 3: valor máximo de R$ 10.000
        // Sempre criamos BigDecimal com String ("10000") para não ter erro de arredondamento
        if (valor.compareTo(new BigDecimal("10000")) > 0) {
            throw new IllegalArgumentException("O valor máximo por depósito é R$ 10.000");
        }

        // Regra 4: atualiza o saldo
        // BigDecimal não usa '+', usa .add() — e sempre guardamos o resultado de volta em this.saldo
        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor) {

        // Regra 1: valor precisa ser maior que zero
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }

        // Regra 2: valor precisa ser múltiplo de R$ 10 (10, 20, 30...)
        if (valor.remainder(new BigDecimal("10")).compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException("O valor deve ser múltiplo de R$ 10");
        }

        // Regra 3: não pode sacar mais do que tem na conta
        if (valor.compareTo(this.saldo) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        // Passou por todas as regras: subtrai o valor do saldo
        this.saldo = this.saldo.subtract(valor);


    }
}