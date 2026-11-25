package com.biblioteca.leonardo.repository;

import com.biblioteca.leonardo.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
