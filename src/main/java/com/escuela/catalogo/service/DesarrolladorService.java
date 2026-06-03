package com.escuela.catalogo.iservice;

import com.escuela.catalogo.entity.Desarrollador;
import com.escuela.catalogo.repository.IDesarrolladorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DesarrolladorService implements IDesarrolladorService {

    @Autowired
    private IDesarrolladorRepository desarrolladorRepo;

    @Override
    public List<Desarrollador> listarTodos() {
        return desarrolladorRepo.findAll();
    }

    @Override
    public Desarrollador guardar(Desarrollador desarrollador) {
        return desarrolladorRepo.save(desarrollador);
    }

    @Override
    public Desarrollador buscarPorId(Long id) {
        return desarrolladorRepo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        desarrolladorRepo.deleteById(id);
    }
}
