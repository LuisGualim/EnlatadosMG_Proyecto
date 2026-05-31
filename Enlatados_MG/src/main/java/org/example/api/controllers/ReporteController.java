package org.example.api.controllers;

import org.example.api.service.Services;
import org.example.reportes.*;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

    private final Services dataService;

    private final ReporteUsuarios reporteUsuarios =
            new ReporteUsuarios();

    private final ReporteClientesAVL reporteClientesAVL =
            new ReporteClientesAVL();

    private final ReporteAlmacen reporteAlmacen =
            new ReporteAlmacen();

    private final ReporteRepartidores reporteRepartidores =
            new ReporteRepartidores();

    private final ReporteVehiculos reporteVehiculos =
            new ReporteVehiculos();

    private final ReportePedidos reportePedidos =
            new ReportePedidos();

    public ReporteController(Services dataService) {
        this.dataService = dataService;
    }

    // =========================================
    // USUARIOS
    // =========================================

    @GetMapping("/usuarios")
    public String generarReporteUsuarios() {

        reporteUsuarios.generarReporte(
                dataService.getListaUsuarios()
        );

        return "Reporte usuarios generado";
    }

    @GetMapping("/usuarios/ver")
    public ResponseEntity<Resource> verReporteUsuarios() {

        return devolverImagen(
                reporteUsuarios.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // CLIENTES AVL
    // =========================================

    @GetMapping("/clientes-avl")
    public String generarReporteClientesAVL() {

        reporteClientesAVL.generarReporte(
                dataService.getArbolClientes()
        );

        return "Reporte AVL generado";
    }

    @GetMapping("/clientes-avl/ver")
    public ResponseEntity<Resource> verReporteClientesAVL() {

        return devolverImagen(
                reporteClientesAVL.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // ALMACEN
    // =========================================

    @GetMapping("/almacen")
    public String generarReporteAlmacen() {

        reporteAlmacen.generarReporte(
                dataService.getPilaCajaAlmacen()
        );

        return "Reporte almacen generado";
    }

    @GetMapping("/almacen/ver")
    public ResponseEntity<Resource> verReporteAlmacen() {

        return devolverImagen(
                reporteAlmacen.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // REPARTIDORES
    // =========================================

    @GetMapping("/repartidores")
    public String generarReporteRepartidores() {

        reporteRepartidores.generarReporte(
                dataService.getColaRepartidores()
        );

        return "Reporte repartidores generado";
    }

    @GetMapping("/repartidores/ver")
    public ResponseEntity<Resource> verReporteRepartidores() {

        return devolverImagen(
                reporteRepartidores.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // VEHICULOS
    // =========================================

    @GetMapping("/vehiculos")
    public String generarReporteVehiculos() {

        reporteVehiculos.generarReporte(
                dataService.getColaVehiculos()
        );

        return "Reporte vehículos generado";
    }

    @GetMapping("/vehiculos/ver")
    public ResponseEntity<Resource> verReporteVehiculos() {

        return devolverImagen(
                reporteVehiculos.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // PEDIDOS
    // =========================================

    @GetMapping("/pedidos")
    public String generarReportePedidos() {

        reportePedidos.generarReporte(
                dataService.getListaPedidos()
        );

        return "Reporte pedidos generado";
    }

    @GetMapping("/pedidos/ver")
    public ResponseEntity<Resource> verReportePedidos() {

        return devolverImagen(
                reportePedidos.getUltimaRutaGenerada()
        );
    }

    // =========================================
    // METODO GENERAL
    // =========================================

    private ResponseEntity<Resource> devolverImagen(String ruta) {

        if (ruta == null) {
            return ResponseEntity.notFound().build();
        }

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return ResponseEntity.notFound().build();
        }

        Resource recurso = new FileSystemResource(archivo);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(recurso);
    }
}