package com.senai.api.controller;

import com.senai.api.dto.CategoriaDto;
import com.senai.api.entity.CategoriaEntity;
import com.senai.api.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {


    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> cadastrar (@RequestBody CategoriaDto dto) {

        boolean retorno = service.cadastrarCategoria(CategoriaDto);
        if (retorno){

        }else{

        }
    }

    @GetMapping
    public ResponseEntity<List<CategoriaEntity>> listar() {
        return ResponseEntity.ok(service.listarCategoriaDto));
    }
}
