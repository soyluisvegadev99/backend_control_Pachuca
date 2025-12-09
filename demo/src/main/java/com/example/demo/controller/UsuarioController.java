package com.example.demo.controller;

import com.example.demo.DTO.LoginRequest;
import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
public class UsuarioController {

    UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping("/usuarios")
    public List<Usuario> listar(){
        return usuarioService.getAll();
    }

    @GetMapping("/usuarios/{id}")
    public Usuario obtenerUsuario(@PathVariable int id_usuario){
        return usuarioService.getOne(id_usuario);
    }

    @PostMapping("/usuarios/registrar")
    public Usuario agregarUsuario(@RequestBody Usuario nuevo_usuario){
        return usuarioService.add(nuevo_usuario);
    }

    @PutMapping("/cambiar-password")
    public ResponseEntity<String> cambiarPassword(
            @RequestParam int id,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {

        boolean cambiado = usuarioService.cambiarPassword(id, oldPassword, newPassword);

        if (cambiado) {
            return ResponseEntity.ok("Contraseña cambiada correctamente ✅");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: contraseña anterior incorrecta o usuario no encontrado ❌");
        }
    }

    @PutMapping("/usuarios/{id}")
    public Usuario actualizarUsuario(@RequestBody Usuario usuario,@PathVariable int id_usuario){
        return usuarioService.update(id_usuario,usuario);
    }

    @DeleteMapping("/usuarios/{id}")

    public void eliminarUsuario(@PathVariable int id_usuario){
        usuarioService.delete(id_usuario);
    }
    /*
    @PostMapping("/usuarios/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
        try{
            Usuario usuario = usuarioService.login(
                    loginRequest.getCorreo(),
                    loginRequest.getPassword()
            );
            return ResponseEntity.ok("Login exitoso. Bienvenido" + usuario.getNombre());
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }

    }*/
}
