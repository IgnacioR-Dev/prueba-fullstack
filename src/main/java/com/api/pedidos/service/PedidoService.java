package com.api.pedidos.service;


import com.api.pedidos.model.Pedido;
import com.api.pedidos.repository.PedidoRepository;
import java.util.List;
import com.api.pedidos.exception.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public Pedido create(Pedido pedido){
        return repository.agregar(pedido);
    }

    public List<Pedido> findAll(){
        return repository.obtenerTodos();
    }

    public Pedido findById(int id){
        Pedido pedido = repository.buscarPorID(id);

        if (pedido == null) {
            throw new ResourceNotFoundException("Pedido no encontrado con id: " + id);
        }

        return pedido;
    }

    public Pedido update(Pedido pedido, int id){
        Pedido existente = repository.buscarPorID(id);

        if (existente == null) {
            throw new ResourceNotFoundException("No se puede actualizar, pedido no existe con id: " + id);
        }

        return repository.modificar(pedido, id);
    }

    public void delete(int id){
        Pedido pedido = repository.buscarPorID(id);

        if (pedido == null) {
            throw new ResourceNotFoundException("No se puede eliminar, pedido no existe con id: " + id);
        }

        repository.eliminar(id);
    }

    public int countAll(){
        return repository.totalPedidos();
    }
}