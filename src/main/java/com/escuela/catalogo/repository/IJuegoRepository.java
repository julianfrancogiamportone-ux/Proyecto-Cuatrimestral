package com.escuela.catalogo.repository;

import com.escuela.catalogo.entity.Juego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IJuegoRepository extends JpaRepository<Juego, Long> {
}
