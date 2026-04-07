package com.senai.api.service;

import com.senai.api.service.*;
import com.senai.api.dto.CategoriaDto;
import com.senai.api.entity.CategoriaEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    private List<CategoriaEntity> categorias = new ArrayList<>();

    public CategoriaEntity criarCategoria(CategoriaDto dto) {

        CategoriaEntity categoria = new CategoriaEntity(dto.getId(), dto.getNome());
        categorias.add(categoria);

        return categoria;
    }

    public List<CategoriaEntity> listarCategorias() {
        return categorias;
    }

    public boolean existeCategoria(Long id) {
        for (CategoriaEntity c : categorias) {
            if (c.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}