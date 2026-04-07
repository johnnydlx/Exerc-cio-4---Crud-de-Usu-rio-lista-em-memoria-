package com.senai.api.controller;

import com.senai.api.dto.ProdutoDto;
import com.senai.api.entity.ProdutoEntity;
import com.senai.api.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody ProdutoDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarProduto(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> listar() {
        return ResponseEntity.ok(service.listarProdutos());
    }

    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<ProdutoEntity>> listarPorCategoria(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarPorCategoria(id));
    }
}