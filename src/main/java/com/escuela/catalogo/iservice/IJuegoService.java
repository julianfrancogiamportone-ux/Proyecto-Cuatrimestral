package com.escuela.catalogo.iservice;

import com.escuela.catalogo.entity.Juego;
import java.util.List;

public interface IJuegoService {
    List<Juego> obtenerTodos();
    Juego guardarJuego(Juego juego);
}