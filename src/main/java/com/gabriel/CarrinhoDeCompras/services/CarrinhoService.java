package com.gabriel.CarrinhoDeCompras.services;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.entities.Produto;
import com.gabriel.CarrinhoDeCompras.repositories.CarrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CarrinhoService {
    @Autowired
    private CarrinhoRepository repository;

    public Carrinho getCarrinho(long id){
        return repository.getReferenceById(id);

    }

    public Carrinho updateCarrinho(Carrinho obj, Long id){
        Carrinho antigo = repository.getReferenceById(id);
        return repository.save(updData(antigo, obj));
    }



    public Carrinho updData(Carrinho antigo, Carrinho novo){
        antigo.setListaProdutos(novo.getListaProdutos());
        return antigo;
    }

}
