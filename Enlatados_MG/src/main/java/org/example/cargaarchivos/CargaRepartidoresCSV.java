package org.example.cargaarchivos;

import org.example.entity.Repartidor;
import org.example.estructuras.colas.ColaRepartidores;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargaRepartidoresCSV {

    public void cargarRepartidores(String rutaArchivo, ColaRepartidores colaRepartidores) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                long cui = Long.parseLong(datos[0]);
                String nombre = datos[1];
                String apellido = datos[2];
                String licencia = datos[3];
                String telefono = datos[4];

                Repartidor repartidor = new Repartidor(
                        cui,
                        nombre,
                        apellido,
                        licencia,
                        telefono
                );

                colaRepartidores.encolar(repartidor);
            }

            System.out.println("Repartidores cargados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al leer archivo CSV de repartidores.");
            e.printStackTrace();
        }
    }
}