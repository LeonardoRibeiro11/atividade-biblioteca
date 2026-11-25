package com.biblioteca.leonardo.controller;

import com.biblioteca.leonardo.model.Livro;
import com.biblioteca.leonardo.repository.LivroRepository;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/livros")
public class LivroController {
    private final LivroRepository livroRepository;

    public LivroController(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("livros", livroRepository.findAll());
        return "livros/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model){
        model.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping
    public String cadastrar(@ModelAttribute Livro livro){
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        Livro livro = livroRepository.findById(id).orElse(null);

        if (livro == null){
            return "redirect:/livros";
        }
        model.addAttribute("livro", livro);
        return "livros/form";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){
       livroRepository.deleteById(id);
        return "redirect:/livros";
    }
}
