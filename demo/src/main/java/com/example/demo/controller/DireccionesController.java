package com.example.demo.controller;

import com.example.demo.model.Direcciones;
import com.example.demo.service.DireccionesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DireccionesController {
    DireccionesService direccionesService;

    public DireccionesController(DireccionesService direccionesService){
        this.direccionesService = direccionesService;
    }

    @GetMapping("/direcciones")
    public List<Direcciones> obtenerDirecciones(){
        return direccionesService.getAll();
    }

    @GetMapping("/direcciones/{id}")
    public Direcciones obtenerDireccion(@PathVariable int id){
        return direccionesService.getDireccion(id);
    }

    @PostMapping("/direcciones")
    public Direcciones agregarnueva(@RequestBody Direcciones direcciones){
        return direccionesService.add(direcciones);
    }

    @PutMapping("/direcciones/{id}")
    public Direcciones modificarDirecciones(@RequestBody Direcciones direcciones, @PathVariable int id){
        return direccionesService.update(direcciones,id);
    }

    @DeleteMapping("/direcciones/{id}")
    public void eliminarDireccion(@PathVariable int id){
        direccionesService.delete(id);
    }


}
