package com.escuela.catalogo.controller;

import com.escuela.catalogo.entity.Desarrollador;
import com.escuela.catalogo.iservice.IDesarrolladorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/desarrolladores")
public class DesarrolladorController {

    @Autowired
    private IDesarrolladorService desarrolladorService;

    @GetMapping("/ver-todos")
    public List<Desarrollador> verTodos() {
        return desarrolladorService.listarTodos();
    }

    @PostMapping("/crear")
    public Desarrollador crearDesarrollador(@RequestBody Desarrollador desarrollador) {
        return desarrolladorService.guardar(desarrollador);
    }
}