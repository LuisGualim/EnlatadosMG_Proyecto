package org.example.api.controllers;

import org.example.api.dto.RepartidorDTO;
import org.example.api.service.Services;
import org.example.entity.Repartidor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/repartidores")
public class RepartidorController {

    private final Services dataService;

    public RepartidorController(Services dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public ResponseEntity<List<Repartidor>> obtenerRepartidores() {
        return ResponseEntity.ok(
                dataService.getColaRepartidores().obtenerTodos()
        );
    }

    @GetMapping("/{cui}")
    public ResponseEntity<Repartidor> obtenerRepartidorPorCui(
            @PathVariable long cui) {

        Repartidor repartidor = dataService
                .getColaRepartidores()
                .buscarPorCui(cui);

        if (repartidor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(repartidor);
    }

    @GetMapping("/siguiente")
    public ResponseEntity<Repartidor> obtenerSiguienteRepartidor() {

        Repartidor repartidor = dataService
                .getColaRepartidores()
                .verFrente();

        if (repartidor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(repartidor);
    }

    @PostMapping
    public ResponseEntity<String> crearRepartidor(
            @RequestBody RepartidorDTO request) {

        Repartidor existente = dataService
                .getColaRepartidores()
                .buscarPorCui(request.getCui());

        if (existente != null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Ya existe un repartidor con ese CUI");
        }

        Repartidor repartidor = new Repartidor(
                request.getCui(),
                request.getNombre(),
                request.getApellidos(),
                request.getLicencia(),
                request.getTelefono()
        );

        dataService.getColaRepartidores().encolar(repartidor);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Repartidor creado correctamente");
    }

    @PutMapping("/{cui}")
    public ResponseEntity<String> modificarRepartidor(
            @PathVariable long cui,
            @RequestBody RepartidorDTO request) {

        boolean modificado = dataService
                .getColaRepartidores()
                .modificar(
                        cui,
                        request.getNombre(),
                        request.getApellidos(),
                        request.getLicencia(),
                        request.getTelefono()
                );

        if (!modificado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Repartidor no encontrado");
        }

        return ResponseEntity.ok(
                "Repartidor modificado correctamente"
        );
    }

    @DeleteMapping("/{cui}")
    public ResponseEntity<String> eliminarRepartidor(
            @PathVariable long cui) {

        boolean eliminado = dataService
                .getColaRepartidores()
                .eliminar(cui);

        if (!eliminado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Repartidor no encontrado");
        }

        return ResponseEntity.ok(
                "Repartidor eliminado correctamente"
        );
    }
    @PostMapping("/cargar-csv")
    public ResponseEntity<String> cargarRepartidoresCsv(@RequestParam("file") MultipartFile file) {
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

                if (datos.length < 5) {
                    lineasInvalidas++;
                    continue;
                }

                try {
                    long cui = Long.parseLong(datos[0].trim());
                    String nombre = datos[1].trim();
                    String apellidos = datos[2].trim();
                    String licencia = datos[3].trim();
                    String telefono = datos[4].trim();

                    if (
                            nombre.isEmpty() ||
                                    apellidos.isEmpty() ||
                                    licencia.isEmpty() ||
                                    telefono.isEmpty()
                    ) {
                        lineasInvalidas++;
                        continue;
                    }

                    Repartidor repartidorExistente = dataService
                            .getColaRepartidores()
                            .buscarPorCui(cui);

                    if (repartidorExistente != null) {
                        duplicados++;
                        continue;
                    }

                    Repartidor nuevoRepartidor = new Repartidor(
                            cui,
                            nombre,
                            apellidos,
                            licencia,
                            telefono
                    );

                    dataService.getColaRepartidores().encolar(nuevoRepartidor);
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
                    .body("Error al cargar repartidores desde CSV: " + e.getMessage());
        }
    }
}