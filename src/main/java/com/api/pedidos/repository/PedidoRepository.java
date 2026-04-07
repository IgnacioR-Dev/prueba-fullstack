package com.api.pedidos.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.api.pedidos.model.Pedido;

@Repository
public class PedidoRepository {

    private List<Pedido> pedidos = new ArrayList<>();
    private int contadorId = 1;

    public List<Pedido> obtenerTodos() {
        return pedidos;
    }

    public Pedido agregar(Pedido pedido) {
        pedido.setId(contadorId++);;
        pedidos.add(pedido);
        return pedido;
    }

    public Pedido buscarPorID(int id) {
        return pedidos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Pedido modificar(Pedido pedido, int id) {
        Pedido buscado = buscarPorID(id);

        if (buscado != null) {
            buscado.setCliente(pedido.getCliente());
            buscado.setActivo(pedido.isActivo());
            buscado.setFecha_pedido(pedido.getFecha_pedido());
            buscado.setCategoria(pedido.getCategoria());
            buscado.setMonto_total(pedido.getMonto_total());
            return buscado;
        }

        return null;
    }

    public boolean eliminar(int id) {
        return pedidos.removeIf(pedido -> pedido.getId() == id);
    }

    public int totalPedidos(){
        return pedidos.size();
    }
}