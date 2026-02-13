package com.gabriel.CarrinhoDeCompras.controllers;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.entities.Produto;
import com.gabriel.CarrinhoDeCompras.services.CarrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class    CarrinhoControler {
    @Autowired
    CarrinhoService service;

    @GetMapping(value = "/carrinho/{id}")
    public ResponseEntity<Carrinho> getCarrinho(@PathVariable Long id){
        return ResponseEntity.ok().body(service.getCarrinho(id));
    }

    @GetMapping(value = "/carrinho")
    public ResponseEntity<List<Carrinho>> getAllCarrinhos(){
        return ResponseEntity.ok().body(service.getTodosCarrinhos());
    }

    @PutMapping(value = "/carrinho/{id}")
    public ResponseEntity<Carrinho> updCarrinho(@PathVariable Long id, @RequestBody Carrinho obj){
        Carrinho c = service.updateCarrinho(obj, id);
        return ResponseEntity.ok().body(c);
    }

    @PutMapping(value = "/carrinho/addProduto/{id}")
    public ResponseEntity<Carrinho> addProduto(@PathVariable Long id, @RequestBody Produto p){
        Carrinho c = service.addProduto(id, p);
        return ResponseEntity.ok().body(c);
    }

    @PostMapping
    public ResponseEntity<Carrinho> insert(@RequestBody Carrinho c){
            Carrinho obj = service.addCarrinho(c);
            return ResponseEntity.ok().body(c);
    }

    @PutMapping(value = "/carrinho/removeproduto/{id}")
    public ResponseEntity<Carrinho> removeProduto(@PathVariable Long id, @RequestBody Carrinho c){
        Carrinho obj = service.removeProduto(c.getId(), id);
        return ResponseEntity.ok().body(c);
    }

    @GetMapping(value = "/carrinho/total/{id}")
    public ResponseEntity<String> calcularTotal(@PathVariable Long id){
        return ResponseEntity.ok().body("Valor total: " + service.calcularTotal(id));
    }

    @GetMapping (value = "/carrinho/desconto/{id}/{desconto}")
    public ResponseEntity<String> descontoTotal(@PathVariable Long id, @PathVariable Double desconto){
        return ResponseEntity.ok().body("Valor total: " + service.desconto(id, desconto));
    }

    @GetMapping(value = "/carrinho/entrega/{id}/{desconto}")
    public ResponseEntity<String> Entrega(@PathVariable Long id, @PathVariable Double desconto){
        return ResponseEntity.ok().body("Valor total: " + service.taxaEntrega(id, desconto));
    }

    @GetMapping(value = "/checkout/{id}/{desconto}")
    public ResponseEntity<String> checkout(@PathVariable Long id, @PathVariable Double desconto){
        return ResponseEntity.ok().body(service.checkout(id, desconto));
    }
}