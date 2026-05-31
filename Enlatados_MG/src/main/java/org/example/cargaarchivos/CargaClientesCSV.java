package org.example.cargaarchivos;

import org.example.entity.Cliente;
import org.example.estructuras.avl.ArbolAVLClientes;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargaClientesCSV {

    public void cargarClientes(String rutaArchivo, ArbolAVLClientes arbolClientes) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                long cui = Long.parseLong(datos[0]);
                String nombre = datos[1];
                String apellido = datos[2];
                String telefono = datos[3];
                String direccion = datos[4];

                Cliente cliente = new Cliente(cui, nombre, apellido, telefono, direccion);

                arbolClientes.insertar(cliente);
            }

            System.out.println("Clientes cargados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al leer archivo CSV de clientes.");
            e.printStackTrace();
        }
    }
}