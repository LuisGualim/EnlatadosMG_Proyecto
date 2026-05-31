package org.example.api.controllers;

import org.example.api.dto.AlmacenDTO;
import org.example.api.service.Services;
import org.example.entity.CajaAlmacen;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/almacen")
public class AlmacenController {

    private final Services dataService;

    public AlmacenController(Services dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/cajas")
    public List<CajaAlmacen> obtenerCajas() {
        return dataService.getPilaCajaAlmacen().obtenerTodos();
    }

    @GetMapping("/cajas/cima")
    public CajaAlmacen obtenerCajaCima() {
        return dataService.getPilaCajaAlmacen().peek();
    }

    @GetMapping("/cajas/total")
    public int obtenerTotalCajas() {
        return dataService.getPilaCajaAlmacen().getTamanio();
    }

    @PostMapping("/cajas")
    public String agregarCajas(@RequestBody AlmacenDTO request) {
        if (request.getCantidad() <= 0) {
            return "La cantidad debe ser mayor a 0";
        }

        dataService
                .getPilaCajaAlmacen()
                .cargarCajasIniciales(request.getCantidad());

        return "Cajas agregadas correctamente al almacén";
    }

    @DeleteMapping("/cajas")
    public CajaAlmacen retirarCaja() {
        return dataService
                .getPilaCajaAlmacen()
                .pop();
    }
}