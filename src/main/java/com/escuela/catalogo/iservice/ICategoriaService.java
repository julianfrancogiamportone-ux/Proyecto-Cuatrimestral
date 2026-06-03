package com.escuela.catalogo.iservice;

import com.escuela.catalogo.entity.Categoria;
import java.util.List;

public interface ICategoriaService {
    List<Categoria> obtenerTodas();
    Categoria crear(Categoria categoria);
}
