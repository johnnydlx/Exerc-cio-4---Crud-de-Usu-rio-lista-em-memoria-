package com.senai.api.service;
import com.senai.api.repositories.CategoriaRepository;
import com.senai.api.service.*;
import com.senai.api.dto.CategoriaDto;
import com.senai.api.entity.CategoriaEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    public boolean cadastrarCategoria(CategoriaDto categoriaDto) {
        return true;
    }

    private CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository, List<CategoriaEntity> categorias) {
        this.repository = repository;
        this.categorias = categorias;
    }

    private List<CategoriaEntity> categorias = new ArrayList<>();

    public CategoriaEntity criarCategoria(CategoriaDto dto) {

        CategoriaEntity categoria = new CategoriaEntity(dto.getId(), dto.getNome());
        repository.save(categoria);


        return categoria;
    }

    public List<CategoriaDto> listarCategoriaDto = new ArrayList<CategoriaDto>() {

        List<CategoriaEntity> listaCaregoria = repository.findAll();

        {
            for (CategoriaEntity categoria : listaCaregoria) ;
        }

    }

}

