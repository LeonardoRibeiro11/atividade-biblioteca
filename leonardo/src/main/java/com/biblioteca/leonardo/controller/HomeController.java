package com.biblioteca.leonardo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.Year;
import java.time.YearMonth;

@Controller
public class HomeController {
    @GetMapping("/")
    public String index(Model model ){
        model.addAttribute("nomeSistema", "Biblioteca Leonardo");
        model.addAttribute("mensagemBoasVindas", "Sistema de gestão de livros");

        model.addAttribute("anoAtual", Year.now().getValue());
        model.addAttribute("statusOperacional", "sistema operando normalmente");

        return "index";
    }

    @GetMapping("/sobre")
    public String sobre(Model model){
        model.addAttribute("nomeEmpresa", "Biblioteca Leonardo");
        model.addAttribute("descrição", "Espaço para acervo literário e organização de empréstimos de livros");

        return "sobre";
    }
}
