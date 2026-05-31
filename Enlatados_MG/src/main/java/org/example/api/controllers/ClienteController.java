package org.example.api.controllers;

import org.example.api.dto.ClienteDTO;
import org.example.api.service.Services;
import org.example.entity.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final Services dataService;

    public ClienteController(Services dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> obtenerClientes() {
        return ResponseEntity.ok(
                dataService.getArbolClientes().obtenerTodos()
        );
    }

    @GetMapping("/{cui}")
    public ResponseEntity<Cliente> obtenerClientePorCui(@PathVariable long cui) {
        Cliente cliente = dataService
                .getArbolClientes()
                .buscar(cui);

        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity<String> crearCliente(@RequestBody ClienteDTO request) {
        Cliente clienteExistente = dataService
                .getArbolClientes()
                .buscar(request.getCui());

        if (clienteExistente != null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Ya existe un cliente con ese CUI");
        }

        Cliente nuevoCliente = new Cliente(
                request.getCui(),
                request.getNombre(),
                request.getApellidos(),
                request.getTelefono(),
                request.getDireccion()
        );

        dataService.getArbolClientes().insertar(nuevoCliente);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Cliente creado correctamente");
    }

    @PutMapping("/{cui}")
    public ResponseEntity<String> modificarCliente(
            @PathVariable long cui,
            @RequestBody ClienteDTO request) {

        boolean modificado = dataService
                .getArbolClientes()
                .modificar(
                        cui,
                        request.getNombre(),
                        request.getApellidos(),
                        request.getTelefono(),
                        request.getDireccion()
                );

        if (!modificado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cliente no encontrado");
        }

        return ResponseEntity.ok("Cliente modificado correctamente");
    }

    @DeleteMapping("/{cui}")
    public ResponseEntity<String> eliminarCliente(@PathVariable long cui) {
        boolean eliminado = dataService
                .getArbolClientes()
                .eliminar(cui);

        if (!eliminado) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cliente no encontrado");
        }

        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
    @PostMapping("/cargar-csv")
    public ResponseEntity<String> cargarClientesCsv(@RequestParam("file") MultipartFile file) {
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
                    String telefono = datos[3].trim();
                    String direccion = datos[4].trim();

                    if (
                            nombre.isEmpty() ||
                                    apellidos.isEmpty() ||
                                    telefono.isEmpty() ||
                                    direccion.isEmpty()
                    ) {
                        lineasInvalidas++;
                        continue;
                    }

                    Cliente clienteExistente = dataService
                            .getArbolClientes()
                            .buscar(cui);

                    if (clienteExistente != null) {
                        duplicados++;
                        continue;
                    }

                    Cliente nuevoCliente = new Cliente(
                            cui,
                            nombre,
                            apellidos,
                            telefono,
                            direccion
                    );

                    dataService.getArbolClientes().insertar(nuevoCliente);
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
                    .body("Error al cargar clientes desde CSV: " + e.getMessage());
        }
    }
}