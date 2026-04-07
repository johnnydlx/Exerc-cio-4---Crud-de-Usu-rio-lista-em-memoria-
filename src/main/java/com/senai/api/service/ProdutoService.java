package com.senai.api.service;

import com.senai.api.dto.ProdutoDto;
import com.senai.api.entity.ProdutoEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    private List<ProdutoEntity> produtos = new ArrayList<>();
    private final CategoriaService categoriaService;

    public ProdutoService(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    public ProdutoEntity criarProduto(ProdutoDto dto) {

        if (!categoriaService.existeCategoria(dto.getCategoriaId())) {
            throw new RuntimeException("Categoria não encontrada");
        }

        ProdutoEntity produto = new ProdutoEntity(
                dto.getId(),
                dto.getNome(),
                dto.getPreco(),
                dto.getCategoriaId()
        );

        produtos.add(produto);

        return produto;
    }

    public List<ProdutoEntity> listarProdutos() {
        return produtos;
    }

    public List<ProdutoEntity> listarPorCategoria(Long categoriaId) {

        List<ProdutoEntity> lista = new ArrayList<>();

        for (ProdutoEntity p : produtos) {
            if (p.getCategoriaId().equals(categoriaId)) {
                lista.add(p);
            }
        }

        return lista;
    }
}