package com.biblioteca.leonardo.controller;

import com.biblioteca.leonardo.model.Livro;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/livros")
public class LivroController {
    private List<Livro> livros = new ArrayList<>();

    @GetMapping
    public String listar(Model model){
        model.addAttribute("livros", livros);
        return "livros/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model){
        model.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping
    public String cadastrar(@ModelAttribute Livro livro){
        livros.add(livro);
        return "redirect:/livros";
    }

    @GetMapping("/excluir/{indice}")
    public String excluir(@PathVariable int indice){
        if (indice >= 0 && indice < livros.size()){
            livros.remove(indice);
        }
        return "redirect:/livros";
    }
}
