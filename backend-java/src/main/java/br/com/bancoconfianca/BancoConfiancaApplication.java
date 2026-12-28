package br.com.bancoconfianca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Anotação que liga a configuração automática do Spring Boot e procura suas classes neste pacote
@SpringBootApplication
public class BancoConfiancaApplication {

    // Ponto de entrada do programa: é por aqui que o Spring Boot sobe o servidor web
    public static void main(String[] args) {
        SpringApplication.run(BancoConfiancaApplication.class, args);
    }
}
