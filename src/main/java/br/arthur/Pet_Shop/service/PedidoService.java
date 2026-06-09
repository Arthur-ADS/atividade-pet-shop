package br.arthur.Pet_Shop.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.arthur.Pet_Shop.model.Pedido;
import br.arthur.Pet_Shop.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    public Pedido salvar(Pedido pedido) {
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setStatus("PENDENTE");
        return repository.save(pedido);
    }

    public Pedido atualizar(Long id, Pedido pedido) {
        buscarPorId(id);
        pedido.setId(id);
        return repository.save(pedido);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}
