package org.example.api.controllers;

import org.example.api.dto.LoginDTO;
import org.example.api.service.Services;
import org.example.entity.Usuario;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private final Services dataService;

    public LoginController(Services dataService) {
        this.dataService = dataService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginDTO request) {

        Usuario usuario = dataService
                .getListaUsuarios()
                .validarLogin(
                        request.getId(),
                        request.getPassword()
                );

        if (usuario == null) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales incorrectas");
        }

        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {

        return ResponseEntity.ok(
                "Sesión cerrada correctamente"
        );
    }

    @GetMapping("/perfil/{id}")
    public ResponseEntity<Usuario> verPerfil(
            @PathVariable int id) {

        Usuario usuario = dataService
                .getListaUsuarios()
                .buscarPorId(id);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }
}