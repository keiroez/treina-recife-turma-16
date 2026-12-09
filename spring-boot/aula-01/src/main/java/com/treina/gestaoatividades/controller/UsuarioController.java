package com.treina.gestaoatividades.controller;

import com.treina.gestaoatividades.modelo.Usuario;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Aula 01 · Live coding: GET /usuarios devolve a lista de usuários em JSON.
 * Os dados ainda estão fixos no código. Na aula 02 a API passa a receber cadastros (POST),
 * e na aula 04 os dados vão para o MySQL.
 */
@RestController
public class UsuarioController {

    @GetMapping("/usuarios")
    public List<Usuario> listar() {
        Usuario lucas = new Usuario("Lucas", "000.000.000-01", "lucas@sgp.com", "Senha@123", LocalDate.of(1990, 5, 10));
        Usuario daniel = new Usuario("Daniel Gonçalves da Paz", "000.000.000-02", "daniel@sgp.com", "Senha@123", LocalDate.of(1991, 8, 22));
        daniel.bloquear();
        return List.of(lucas, daniel);
    }
}
