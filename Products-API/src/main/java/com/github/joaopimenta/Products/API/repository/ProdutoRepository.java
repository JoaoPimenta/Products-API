package com.github.joaopimenta.Products.API.repository;

import com.github.joaopimenta.Products.API.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
}
