package com.biblioteca.leonardo.controller;

import com.biblioteca.leonardo.model.Categoria;
import com.biblioteca.leonardo.repository.CategoriaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "categorias/lista";
    }

    @GetMapping("/novo")
    public String formulario(Model model){
            model.addAttribute("categoria", new Categoria());
            return "categorias/form";
    }

    @PostMapping
    public String cadastrar(@ModelAttribute Categoria categoria){
        categoriaRepository.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        Categoria categoria = categoriaRepository.findById(id).orElse(null);
        if (categoria == null){
            return "redirect:/categorias";
        }
        model.addAttribute("categoria", categoria);
        return "categorias/form";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){
        categoriaRepository.deleteById(id);
        return "redirect:/categorias";
    }
}
