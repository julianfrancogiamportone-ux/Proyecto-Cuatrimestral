package com.escuela.catalogo.repository;

import com.escuela.catalogo.entity.Desarrollador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDesarrolladorRepository extends JpaRepository<Desarrollador, Long> {
}