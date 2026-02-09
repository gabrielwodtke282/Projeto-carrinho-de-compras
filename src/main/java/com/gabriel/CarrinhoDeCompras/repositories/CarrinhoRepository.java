package com.gabriel.CarrinhoDeCompras.repositories;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {
}
