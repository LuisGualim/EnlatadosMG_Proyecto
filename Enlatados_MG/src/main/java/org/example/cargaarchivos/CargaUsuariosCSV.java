package org.example.cargaarchivos;

import org.example.entity.Usuario;
import org.example.estructuras.listas.ListaUsuarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargaUsuariosCSV {

    public void cargarUsuarios(String rutaArchivo, ListaUsuarios listaUsuarios) {

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            // Saltar encabezado
            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String apellido = datos[2];
                String password = datos[3];

                Usuario usuario = new Usuario(
                        id,
                        nombre,
                        apellido,
                        password
                );

                listaUsuarios.insertar(usuario);
            }

            System.out.println("Usuarios cargados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al leer archivo CSV.");
            e.printStackTrace();
        }
    }
}