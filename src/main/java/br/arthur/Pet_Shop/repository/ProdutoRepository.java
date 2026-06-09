package br.arthur.Pet_Shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.arthur.Pet_Shop.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
