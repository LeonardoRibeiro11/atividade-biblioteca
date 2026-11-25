package com.biblioteca.leonardo.repository;

import com.biblioteca.leonardo.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
