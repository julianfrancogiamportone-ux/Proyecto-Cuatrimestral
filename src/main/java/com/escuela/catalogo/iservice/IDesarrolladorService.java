package com.escuela.catalogo.iservice;

import com.escuela.catalogo.entity.Desarrollador;
import java.util.List;

public interface IDesarrolladorService {
    List<Desarrollador> listarTodos();
    Desarrollador guardar(Desarrollador desarrollador);
    Desarrollador buscarPorId(Long id);
    void eliminar(Long id);
}