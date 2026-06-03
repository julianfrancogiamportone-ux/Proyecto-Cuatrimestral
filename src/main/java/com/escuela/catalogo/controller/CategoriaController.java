package com.escuela.catalogo.controller;

import com.escuela.catalogo.entity.Categoria;
import com.escuela.catalogo.iservice.ICategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private ICategoriaService categoriaService;

    @GetMapping("/lista")
    public List<Categoria> listarCategorias() {
        return categoriaService.obtenerTodas();
    }
}