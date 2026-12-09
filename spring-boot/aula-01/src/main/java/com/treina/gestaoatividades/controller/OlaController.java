package com.treina.gestaoatividades.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Aula 01 · O primeiro endpoint: GET /ola devolve um texto.
 * Abra http://localhost:8080/ola no navegador.
 */
@RestController
public class OlaController {

    @GetMapping("/ola")
    public String ola() {
        return "Olá! A API do projeto está no ar.";
    }
}
