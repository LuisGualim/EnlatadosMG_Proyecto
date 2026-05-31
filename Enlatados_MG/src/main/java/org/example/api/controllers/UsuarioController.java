package org.example.api.controllers;

import org.example.api.dto.UsuarioDTO;
import org.example.api.service.Services;
import org.example.entity.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final Services dataService;

    public UsuarioController(Services dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerUsuarios() {
        List<Usuario> usuarios = dataService
                .getListaUsuarios()
                .obtenerTodos();

        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable int id) {
        Usuario usuario = dataService
                .getListaUsuarios()
                .buscarPorId(id);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }

    @PostMapping
    public ResponseEntity<String> crearUsuario(@RequestBody UsuarioDTO request) {
        Usuario existente = dataService
                .getListaUsuarios()
                .buscarPorId(request.getId());

        if (existente != null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Ya existe un usuario con ese ID");
        }

        Usuario usuario = new Usuario(
                request.getId(),
                request.getNombre(),
                request.getApellidos(),
                request.getPassword()
        );

        dataService
                .getListaUsuarios()
                .insertar(usuario);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Usuario creado correctamente");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> modificarUsuario(
            @PathVariable int id,
            @RequestBody UsuarioDTO request) {

        boolean modificado = dataService
                .getListaUsuarios()
                .modificar(
                        id,
                        request.getNombre(),
                        request.getApellidos(),
                        request.getPassword()
                );

        if (!modificado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado");
        }

        return ResponseEntity.ok("Usuario modificado correctamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable int id) {
        boolean eliminado = dataService
                .getListaUsuarios()
                .eliminarPorId(id);

        if (!eliminado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado");
        }

        return ResponseEntity.ok("Usuario eliminado correctamente");
    }
    @PostMapping("/cargar-csv")
    public ResponseEntity<String> cargarUsuariosCsv(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("El archivo CSV está vacío");
        }

        int insertados = 0;
        int duplicados = 0;
        int lineasInvalidas = 0;

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {

                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length < 4) {
                    lineasInvalidas++;
                    continue;
                }

                try {
                    int id = Integer.parseInt(datos[0].trim());
                    String nombre = datos[1].trim();
                    String apellidos = datos[2].trim();
                    String password = datos[3].trim();

                    if (
                            nombre.isEmpty() ||
                                    apellidos.isEmpty() ||
                                    password.isEmpty()
                    ) {
                        lineasInvalidas++;
                        continue;
                    }

                    Usuario existente = dataService
                            .getListaUsuarios()
                            .buscarPorId(id);

                    if (existente != null) {
                        duplicados++;
                        continue;
                    }

                    Usuario nuevoUsuario = new Usuario(
                            id,
                            nombre,
                            apellidos,
                            password
                    );

                    dataService
                            .getListaUsuarios()
                            .insertar(nuevoUsuario);

                    insertados++;

                } catch (NumberFormatException e) {
                    lineasInvalidas++;
                }
            }

            return ResponseEntity.ok(
                    "Carga finalizada. Insertados: " + insertados +
                            ", duplicados: " + duplicados +
                            ", líneas inválidas: " + lineasInvalidas
            );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al cargar usuarios desde CSV: " + e.getMessage());
        }
    }
}