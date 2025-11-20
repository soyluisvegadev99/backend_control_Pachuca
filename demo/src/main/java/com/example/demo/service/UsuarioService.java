package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    PasswordEncoder passwordEncoder;
    UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> getAll(){
        return usuarioRepository.findAll();
    }

    public Usuario getOne(int id_usuario){
        return usuarioRepository.findById(id_usuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario add(Usuario newUser){
        if (usuarioRepository.findByCorreo(newUser.getCorreo()).isPresent()) {
            throw new RuntimeException("Ya existe un usuario con ese correo electrónico");
        }
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

        return usuarioRepository.save(newUser);
    }

    public Usuario update(int id, Usuario datosActualizados) {
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con ID " + id + " no encontrado"));

        usuarioExistente.setNombre(datosActualizados.getNombre());
        usuarioExistente.setApellido(datosActualizados.getApellido());
        usuarioExistente.setUsuario(datosActualizados.getUsuario());

        return usuarioRepository.save(usuarioExistente);
    }
    public boolean cambiarPassword(int idUsuario, String passwordActual, String nuevaPassword) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(passwordActual, usuario.getPassword())) {
            throw new RuntimeException("La contraseña actual no es correcta");
        }

        usuario.setPassword(passwordEncoder.encode(nuevaPassword));
        usuarioRepository.save(usuario);

        return true;
    }


    public void delete(int id_usuario){
        if (!usuarioRepository.existsById(id_usuario)) {
            throw new RuntimeException("Usuario con ID " + id_usuario + " no encontrado");
        }

        usuarioRepository.deleteById(id_usuario);

    }

    public Usuario login(String correo, String password){
        Usuario user = usuarioRepository.findByCorreo(correo).orElseThrow(
                ()-> new RuntimeException("Usuario con correo no encontrado")
        );
        if(!passwordEncoder.matches(password, user.getPassword()));
        return user;
    }




}
