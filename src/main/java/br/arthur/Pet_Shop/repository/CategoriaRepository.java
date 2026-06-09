package br.arthur.Pet_Shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.arthur.Pet_Shop.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}