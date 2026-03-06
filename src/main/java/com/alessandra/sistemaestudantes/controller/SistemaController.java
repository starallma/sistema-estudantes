package com.alessandra.sistemaestudantes.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SistemaController {

    @GetMapping("/api/sistema/info")
    public String infoSistema() {
        return "Sistema de Cadastro de Estudantes - Versão 1.0 - Status: Operacional - Data/Hora: " + java.time.LocalDateTime.now();
    }

}