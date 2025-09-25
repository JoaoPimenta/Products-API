package com.github.joaopimenta.Products.API.repository;

import com.github.joaopimenta.Products.API.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, String> {

    List<Produto> findByNome(String nome);

}
