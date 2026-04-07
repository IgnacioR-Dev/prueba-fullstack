package com.api.pedidos.controller;


import com.api.pedidos.model.Pedido;
import com.api.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/pedidos")
public class PedidoController {

    @Autowired
    PedidoService service; //Inyeccion de dependencia automatica con autowired, para evitar boilerplate. Lo hice en todos los repos donde se necesita.

    @PostMapping
    public ResponseEntity<Pedido> postPedido(@Valid @RequestBody Pedido pedido) {
        Pedido p = service.create(pedido);
        return ResponseEntity.status(201).body(p);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> getAll(){
        List<Pedido> pedidos = service.findAll();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("{id}")
    public ResponseEntity<Pedido> getById(@PathVariable int id){
        Pedido pedido = service.findById(id);
        return ResponseEntity.ok(pedido);
    }

    @PutMapping("{id}")
    public ResponseEntity<Pedido> put(@PathVariable int id, @Valid @RequestBody Pedido pedido){
        Pedido updated = service.update(pedido, id);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }


}