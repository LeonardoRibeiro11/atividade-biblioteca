package com.biblioteca.leonardo.controller;

import com.biblioteca.leonardo.model.Autor;
import com.biblioteca.leonardo.repository.AutorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/autores")
public class AutorController {
    private final AutorRepository autorRepository;

    public AutorController(AutorRepository autorRepository){
        this.autorRepository = autorRepository;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("autores", autorRepository.findAll());
        return "autores/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model){
        model.addAttribute("autor", new Autor());
        return "autores/form";
    }

    @PostMapping
    public String cadastrar(@ModelAttribute Autor autor){
        autorRepository.save(autor);
        return "redirect:/autores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        Autor autor = autorRepository.findById(id).orElse(null);
        if (autor == null){
            return "redirect:/autores";
        }
        model.addAttribute("autor", autor);
        return "autores/form";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){
        autorRepository.deleteById(id);
        return "redirect:/autores";
    }
}
