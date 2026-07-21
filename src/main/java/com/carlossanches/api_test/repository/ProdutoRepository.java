package com.carlossanches.api_test.repository;

import com.carlossanches.api_test.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
