package com.alessandra.sistemaestudantes.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    List<String> cursos = List.of(
            "Engenharia de Software",
            "Ciência da Computação",
            "Sistemas de Informação",
            "Análise e Desenvolvimento de Sistemas",
            "Engenharia da Computação"
    );

    @GetMapping
    public List<String> listarCursos() {
        return cursos;
    }

    @GetMapping("/{id}")
    public String buscarCurso(@PathVariable int id) {

        if (id > 0 && id <= cursos.size()) {
            return cursos.get(id - 1);
        }

        return "Curso não encontrado";
    }

}
