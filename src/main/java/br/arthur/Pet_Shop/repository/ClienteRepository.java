package br.arthur.Pet_Shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.arthur.Pet_Shop.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
