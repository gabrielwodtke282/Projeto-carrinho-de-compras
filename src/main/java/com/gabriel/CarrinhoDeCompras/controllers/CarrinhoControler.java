package com.gabriel.CarrinhoDeCompras.controllers;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.entities.Produto;
import com.gabriel.CarrinhoDeCompras.services.CarrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CarrinhoControler {
    @Autowired
    CarrinhoService service;

    @GetMapping(value = "/carrinho/{id}")
    public ResponseEntity<Carrinho> getCarrinho(@PathVariable Long id){
        return ResponseEntity.ok().body(service.getCarrinho(id));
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




}
