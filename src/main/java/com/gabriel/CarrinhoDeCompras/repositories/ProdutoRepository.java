package com.gabriel.CarrinhoDeCompras.repositories;

import com.gabriel.CarrinhoDeCompras.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
