package com.escuela.catalogo.service;

import com.escuela.catalogo.entity.Juego;
import com.escuela.catalogo.iservice.IJuegoService;
import com.escuela.catalogo.repository.IJuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JuegoService implements IJuegoService {

    @Autowired
    private IJuegoRepository juegoRepo;

    @Override
    public List<Juego> obtenerTodos() {
        return juegoRepo.findAll();
    }

    @Override
    public Juego guardarJuego(Juego juego) {
        return juegoRepo.save(juego);
    }
}