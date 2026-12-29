package br.com.bancoconfianca.utilitario;

import java.util.LinkedHashMap;
import java.util.Map;

public class CalculadoraCedulas {
    public static Map<Integer, Integer> calcular(int valor) {
        int[] cedulas = {100, 50, 20, 10};
        Map<Integer, Integer> resultado = new LinkedHashMap<>();
        int restante = valor;

        for (int cedula : cedulas) {
            int quantidade = restante / cedula;
            resultado.put(cedula, quantidade);
            restante = restante % cedula;
        }

        return resultado;
    }

}