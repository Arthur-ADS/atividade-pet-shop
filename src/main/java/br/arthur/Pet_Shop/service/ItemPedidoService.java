package br.arthur.Pet_Shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.arthur.Pet_Shop.model.ItemPedido;
import br.arthur.Pet_Shop.repository.ItemPedidoRepository;

@Service
public class ItemPedidoService {

    @Autowired
    private ItemPedidoRepository repository;

    public List<ItemPedido> listarTodos() {
        return repository.findAll();
    }

    public ItemPedido buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));
    }

    public ItemPedido salvar(ItemPedido item) {
        return repository.save(item);
    }

    public ItemPedido atualizar(Long id, ItemPedido item) {
        buscarPorId(id);
        item.setId(id);
        return repository.save(item);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}
