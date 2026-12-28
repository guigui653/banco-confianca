package br.com.bancoconfianca;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {

    @GetMapping("/teste")
    public String ola() {
        return "Banco Confiança está no ar!";
    }
}