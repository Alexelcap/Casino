package com.casino.juegos.servicio;

import java.util.List;
import com.casino.juegos.entidad.Videojuego;

public interface VideojuegoServicio {

    List<Videojuego> obtenerVideojuegos();
    Videojuego obtenerVideojuegoPorId(int id);
    void agregarVideojuego(Videojuego videojuego);
    void actualizarVideojuego(Videojuego videojuego);
    void eliminarVideojuego(int id);
}