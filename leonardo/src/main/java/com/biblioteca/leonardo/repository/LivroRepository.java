package com.biblioteca.leonardo.repository;

import com.biblioteca.leonardo.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
