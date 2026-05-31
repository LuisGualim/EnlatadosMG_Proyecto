package org.example.api.controllers;

import org.example.api.dto.VehiculoDTO;
import org.example.api.service.Services;
import org.example.entity.Vehiculo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    private final Services dataService;

    public VehiculoController(Services dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerVehiculos() {

        return ResponseEntity.ok(
                dataService.getColaVehiculos().obtenerTodos()
        );
    }

    @GetMapping("/{placa}")
    public ResponseEntity<Vehiculo> obtenerVehiculoPorPlaca(
            @PathVariable String placa) {

        Vehiculo vehiculo = dataService
                .getColaVehiculos()
                .buscarPorPlaca(placa);

        if (vehiculo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehiculo);
    }

    @GetMapping("/siguiente")
    public ResponseEntity<Vehiculo> obtenerSiguienteVehiculo() {

        Vehiculo vehiculo = dataService
                .getColaVehiculos()
                .verFrente();

        if (vehiculo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehiculo);
    }

    @PostMapping
    public ResponseEntity<String> crearVehiculo(
            @RequestBody VehiculoDTO request) {

        Vehiculo existente = dataService
                .getColaVehiculos()
                .buscarPorPlaca(request.getPlaca());

        if (existente != null) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Ya existe un vehículo con esa placa");
        }

        Vehiculo vehiculo = new Vehiculo(
                request.getPlaca(),
                request.getMarca(),
                request.getModelo(),
                request.getColor(),
                request.getAnio()
        );

        dataService
                .getColaVehiculos()
                .encolar(vehiculo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Vehículo creado correctamente");
    }

    @PutMapping("/{placa}")
    public ResponseEntity<String> modificarVehiculo(
            @PathVariable String placa,
            @RequestBody VehiculoDTO request) {

        boolean modificado = dataService
                .getColaVehiculos()
                .modificar(
                        placa,
                        request.getMarca(),
                        request.getModelo(),
                        request.getColor(),
                        request.getAnio()
                );

        if (!modificado) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Vehículo no encontrado");
        }

        return ResponseEntity.ok(
                "Vehículo modificado correctamente"
        );
    }

    @DeleteMapping("/{placa}")
    public ResponseEntity<String> eliminarVehiculo(
            @PathVariable String placa) {

        boolean eliminado = dataService
                .getColaVehiculos()
                .eliminar(placa);

        if (!eliminado) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Vehículo no encontrado");
        }

        return ResponseEntity.ok(
                "Vehículo eliminado correctamente"
        );
    }

    @PostMapping("/cargar-csv")
    public ResponseEntity<String> cargarVehiculosCsv(@RequestParam("file") MultipartFile file) {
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
                    String placa = datos[0].trim().toUpperCase();
                    String marca = datos[1].trim();
                    String modelo = datos[2].trim();
                    String color = datos[3].trim();
                    int anio = Integer.parseInt(datos[4].trim());

                    if (
                            placa.isEmpty() ||
                                    marca.isEmpty() ||
                                    modelo.isEmpty() ||
                                    color.isEmpty()
                    ) {
                        lineasInvalidas++;
                        continue;
                    }

                    Vehiculo vehiculoExistente = dataService
                            .getColaVehiculos()
                            .buscarPorPlaca(placa);

                    if (vehiculoExistente != null) {
                        duplicados++;
                        continue;
                    }

                    Vehiculo nuevoVehiculo = new Vehiculo(
                            placa,
                            marca,
                            modelo,
                            color,
                            anio
                    );

                    dataService.getColaVehiculos().encolar(nuevoVehiculo);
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
                    .body("Error al cargar vehículos desde CSV: " + e.getMessage());
        }
    }
}