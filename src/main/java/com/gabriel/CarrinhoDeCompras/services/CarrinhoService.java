package com.gabriel.CarrinhoDeCompras.services;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.entities.Produto;
import com.gabriel.CarrinhoDeCompras.repositories.CarrinhoRepository;
import com.gabriel.CarrinhoDeCompras.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarrinhoService {
    @Autowired
    private CarrinhoRepository repository;
    @Autowired
    private ProdutoRepository produtoRep;

    public Carrinho getCarrinho(long id) {
        return repository.getReferenceById(id);
    }

    public Carrinho addCarrinho(Carrinho obj){
        return repository.save(obj);
    }

    public List<Carrinho> getTodosCarrinhos(){
        return repository.findAll();
    }

    public Carrinho updateCarrinho(Carrinho obj, Long id){
        Carrinho antigo = repository.getReferenceById(id);
        return repository.save(updData(antigo, obj));
    }

    public Carrinho addProduto(Long id, Produto p){
        Carrinho c = repository.getReferenceById(id);
        p.setCarrinho(c);
        c.getListaProdutos().add(p);
        return repository.save(c);
    }


    public Carrinho updData(Carrinho antigo, Carrinho novo){
        antigo.getListaProdutos().clear();
        antigo.getListaProdutos().addAll(novo.getListaProdutos());
        return antigo;
    }

    public Carrinho removeProduto(Long idCarrinho, Long idProduto){
        Carrinho c = repository.getReferenceById(idCarrinho);
        Produto p = produtoRep.getReferenceById(idProduto);
        p.setCarrinho(null);
        c.getListaProdutos().remove(p);
        c = repository.save(c);
        return c;
    }

    public Double calcularTotal(Long id){
        Carrinho c = repository.getReferenceById(id);
        Double preco= 0.0;
        for(Produto p : c.getListaProdutos()){
            preco += p.getPreco();
        }
        return preco;
    }

    public Double desconto(Long id, Double taxaDesconto){
        taxaDesconto = 1 - taxaDesconto/100;
        return calcularTotal(id) * taxaDesconto;
    }

    public Double taxaEntrega(Long id, Double taxaDesconto){
        Carrinho c = repository.getReferenceById(id);
        List<Produto> produtos = c.getListaProdutos();
        int tamanho = produtos.size();
        Double total = 0.0;
        if(taxaDesconto > 0){
            total = desconto(id, taxaDesconto);
            return total + (calculotaxa(total, tamanho));
        }
        else{
            total = calcularTotal(id);
            return total + (calculotaxa(total, tamanho));
        }
    }

    public String checkout(Long id,Double taxaDesconto){
        Carrinho c = repository.getReferenceById(id);
        int tamanho = c.getListaProdutos().size();
        Double total = taxaEntrega( id, taxaDesconto);
        Double taxaEntrega = calculotaxa(total, tamanho);
        return "---RESUMO CHECKOUT--- " +
                "\nTotal de items: " + tamanho +
                "\nTaxa de entrega: "+ taxaEntrega +
                "\nTotal do desconto: " + taxaDesconto + "%" +
                "\n------\nTotal do pedido: " + total;
    }

    public Double calculotaxa(Double total, int tamanho){
        return tamanho + total * 0.05;
    }
}
