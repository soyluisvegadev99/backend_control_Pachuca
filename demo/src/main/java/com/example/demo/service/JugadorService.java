package com.example.demo.service;
import com.example.demo.model.Jugador;
import com.example.demo.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    // Obtener todos los jugadores
    public List<Jugador> obtenerTodos() {
        return jugadorRepository.findAll();
    }

    // Obtener un jugador por ID
    public Jugador obtenerJugador(int id) {
        return jugadorRepository.findById(id).orElse(null);
    }

    // Crear un nuevo jugador
    public Jugador guardar(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    // Actualizar jugador existente
    public Jugador actualizar(int id, Jugador datosActualizados) {
        datosActualizados.setId_jugador(id);
        return jugadorRepository.save(datosActualizados);
    }

    // Eliminar un jugador
    public void eliminar(int id) {
        if (!jugadorRepository.existsById(id)) {
            throw new RuntimeException("Jugador con ID " + id + " no encontrado");
        }
        jugadorRepository.deleteById(id);
    }
}
