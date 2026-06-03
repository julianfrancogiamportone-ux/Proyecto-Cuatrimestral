package com.escuela.catalogo.controller;

import com.escuela.catalogo.entity.Juego;
import com.escuela.catalogo.iservice.IJuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/juegos")
public class JuegoController {

    @Autowired
    private IJuegoService juegoService;

    @GetMapping("/listar")
    public List<Juego> listarJuegos() {
        return juegoService.obtenerTodos();
    }

    @PostMapping("/nuevo")
    public Juego agregarJuego(@RequestBody Juego juego) {
        return juegoService.guardarJuego(juego);
    }
}