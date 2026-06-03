package com.escuela.catalogo.service;

import com.escuela.catalogo.entity.Categoria;
import com.escuela.catalogo.repository.ICategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.escuela.catalogo.iservice.ICategoriaService;
import java.util.List;

@Service
public class CategoriaService implements ICategoriaService {

    @Autowired
    private ICategoriaRepository categoriaRepo;

    @Override
    public List<Categoria> obtenerTodas() {
        return categoriaRepo.findAll();
    }

    @Override
    public Categoria crear(Categoria categoria) {
        return categoriaRepo.save(categoria);
    }
}