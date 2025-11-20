package com.example.demo.controller;

import com.example.demo.model.Jugador;
import com.example.demo.service.JugadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JugadorController {
    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @GetMapping("/jugadores")
    public List<Jugador> listar() {
        return jugadorService.obtenerTodos();
    }

    @GetMapping("/jugadores/{id}")
    public Jugador obtenerJugador(@PathVariable int id){
        return jugadorService.obtenerJugador(id);
    }

    @PostMapping("/jugadores")
    public Jugador agregar(@RequestBody Jugador jugador) {
        return jugadorService.guardar(jugador);
    }

    @PutMapping("/jugadores/{id}")
    public Jugador actualizar(@PathVariable int id, @RequestBody Jugador jugador) {
        return jugadorService.actualizar(id, jugador);
    }

    @DeleteMapping("/jugadores/{id}")
    public void eliminar(@PathVariable int id) {
        jugadorService.eliminar(id);
    }
}
