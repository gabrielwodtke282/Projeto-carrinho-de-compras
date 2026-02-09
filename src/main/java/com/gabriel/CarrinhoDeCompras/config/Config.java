package com.gabriel.CarrinhoDeCompras.config;

import com.gabriel.CarrinhoDeCompras.entities.Carrinho;
import com.gabriel.CarrinhoDeCompras.repositories.CarrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class Config implements CommandLineRunner {
    @Autowired
    private CarrinhoRepository carrinhoRepository;

    @Override
    public void run(String... args) throws Exception {
    }
    }

