package com.carlossanches.api_test.controller;

import com.carlossanches.api_test.model.Produto;
import com.carlossanches.api_test.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoRepository repo;

    public ProdutoController(ProdutoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Produto> listar() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody Produto p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
    }
}