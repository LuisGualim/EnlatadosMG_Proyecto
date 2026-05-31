package org.example.api.controllers;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/archivos-reportes")
public class ArchivoReporteController {

    @GetMapping("/{nombreArchivo}")
    public ResponseEntity<Resource> verReporte(@PathVariable String nombreArchivo) {

        File archivo = new File("reportes/" + nombreArchivo);

        if (!archivo.exists()) {
            return ResponseEntity.notFound().build();
        }

        Resource recurso = new FileSystemResource(archivo);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(recurso);
    }
}