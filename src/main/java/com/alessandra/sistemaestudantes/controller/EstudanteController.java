package com.alessandra.sistemaestudantes.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    @GetMapping("/{matricula}")
    public String buscarEstudante(@PathVariable String matricula) {

        if (matricula.equals("2024001")) {
            return "Matricula: 2024001 | Nome: João Silva | Curso: Engenharia de Software | Semestre: 3";
        }

        if (matricula.equals("2024002")) {
            return "Matricula: 2024002 | Nome: Maria Oliveira | Curso: Ciência da Computação | Semestre: 2";
        }

        if (matricula.equals("2024003")) {
            return "Matricula: 2024003 | Nome: Pedro Santos | Curso: Sistemas de Informação | Semestre: 1";
        }

        return "Estudante não encontrado";
    }

    @GetMapping("/situacao/{matricula}")
    public String situacaoMatricula(@PathVariable String matricula) {

        if (matricula.equals("2024001")) {
            return "Situação: Ativo";
        }

        if (matricula.equals("2024002")) {
            return "Situação: Trancado";
        }

        if (matricula.equals("2024003")) {
            return "Situação: Ativo";
        }

        return "Matrícula não encontrada";
    }

}