package com.example.demo.service;

import com.example.demo.model.Direcciones;
import com.example.demo.repository.DireccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DireccionesService {
    DireccionRepository direccionRepository;

    public DireccionesService(DireccionRepository direccionRepository){
        this.direccionRepository = direccionRepository;
    }

    public List<Direcciones> getAll(){
        return direccionRepository.findAll();
    }

    public Direcciones getDireccion(int id_direccion){
        return direccionRepository.findById(id_direccion).orElseThrow(() -> new RuntimeException("Direccion no encontrada"));
    }

    public Direcciones add(Direcciones nuevaDireccion){
        return direccionRepository.save(nuevaDireccion);
    }
    public Direcciones update(Direcciones datosdireccion, int id_direccion){
        Direcciones direccion = direccionRepository.findById(id_direccion)
                .orElseThrow(()-> new RuntimeException("Direccion no encontrada"));

        direccion.setBarrio(datosdireccion.getBarrio());
        direccion.setCalle(datosdireccion.getCalle());
        direccion.setEstado(datosdireccion.getEstado());
        direccion.setNumero(datosdireccion.getNumero());
        direccion.setMunicipio(datosdireccion.getMunicipio());
        direccion.setPais(datosdireccion.getPais());

        return direccionRepository.save(direccion);
    }

    public void delete(int id_direccion){
        if(!direccionRepository.existsById(id_direccion)){
            throw new RuntimeException("Direccion no encontrada");
        }
        direccionRepository.deleteById(id_direccion);
    }
}
