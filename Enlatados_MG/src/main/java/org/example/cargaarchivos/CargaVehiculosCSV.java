package org.example.cargaarchivos;

import org.example.entity.Vehiculo;
import org.example.estructuras.colas.ColaVehiculos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargaVehiculosCSV {

    public void cargarVehiculos(String rutaArchivo, ColaVehiculos colaVehiculos) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String placa = datos[0];
                String marca = datos[1];
                String modelo = datos[2];
                String color = datos[3];
                int anio = Integer.parseInt(datos[4]);

                Vehiculo vehiculo = new Vehiculo(
                        placa,
                        marca,
                        modelo,
                        color,
                        anio
                );

                colaVehiculos.encolar(vehiculo);
            }

            System.out.println("Vehículos cargados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al leer archivo CSV de vehículos.");
            e.printStackTrace();
        }
    }
}