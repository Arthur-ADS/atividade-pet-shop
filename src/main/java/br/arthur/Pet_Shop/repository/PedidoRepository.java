package br.arthur.Pet_Shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.arthur.Pet_Shop.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
