package br.com.bancoconfianca.modelo;

import br.com.bancoconfianca.utilitario.GeradorNumeroCartao;
import java.time.LocalDate;

public class Cliente {

    // Atributos (campos) privados: só a própria classe acessa diretamente
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;
    private String senhaApp;
    private String senhaCartao;
    private String numeroCartao;

    public Cliente(String nome, String cpf, LocalDate dataNascimento, String email, String telefone, String senhaApp, String senhaCartao) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        this.senhaApp = senhaApp;
        this.senhaCartao = senhaCartao;
        this.numeroCartao = GeradorNumeroCartao.gerar();
    }

    public String getNome() {
        return this.nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public LocalDate getDataNascimento() {
        return this.dataNascimento;
    }

    public String getEmail() {
        return this.email;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public String getSenhaApp() {
        return this.senhaApp;
    }

    public String getSenhaCartao() {
        return this.senhaCartao;
    }

    public String getNumeroCartao() {
        return this.numeroCartao;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;

    }
    public void setSenhaApp(String senhaApp) {
        this.senhaApp = senhaApp;
    }
    public void setSenhaCartao(String senhaCartao) {
        this.senhaCartao = senhaCartao;
    }
}