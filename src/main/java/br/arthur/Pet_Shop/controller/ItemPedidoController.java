package br.arthur.Pet_Shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.arthur.Pet_Shop.model.ItemPedido;
import br.arthur.Pet_Shop.service.ItemPedidoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/itens-pedido")
public class ItemPedidoController {

    @Autowired
    private ItemPedidoService service;

    @GetMapping
    public List<ItemPedido> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ItemPedido buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ItemPedido salvar(@RequestBody @Valid ItemPedido item) {
        return service.salvar(item);
    }

    @PutMapping("/{id}")
    public ItemPedido atualizar(@PathVariable Long id, @RequestBody @Valid ItemPedido item) {
        return service.atualizar(id, item);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
