package com.casino.juegos.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.casino.juegos.entidad.Videojuego;

@Repository
public interface VideojuegoRepositorio extends JpaRepository<Videojuego, Integer> {

}