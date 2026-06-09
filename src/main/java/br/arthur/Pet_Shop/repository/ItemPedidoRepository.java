package br.arthur.Pet_Shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.arthur.Pet_Shop.model.ItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
}
