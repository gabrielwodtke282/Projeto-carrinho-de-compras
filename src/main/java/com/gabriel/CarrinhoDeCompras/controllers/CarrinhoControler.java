package com.gabriel.CarrinhoDeCompras.controllers;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.services.CarrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class CarrinhoControler {
    @Autowired
    CarrinhoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<Carrinho> getCarrinho(@PathVariable Long id){
        return ResponseEntity.ok().body(service.getCarrinho(id));
    }

    @PutMapping(value = "{id}")
    public ResponseEntity<Carrinho> updCarrinho(@PathVariable Long id, @RequestBody Carrinho obj){
        Carrinho c = service.updateCarrinho(obj, id);
        return ResponseEntity.ok().body(c);
    }


}
