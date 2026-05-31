package org.example.reportes;

import org.example.entity.Usuario;
import org.example.estructuras.listas.ListaUsuarios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReporteUsuarios {

    private String ultimaRutaGenerada;

    public String generarDot(ListaUsuarios listaUsuarios) {

        List<Usuario> usuarios = listaUsuarios.obtenerTodos();

        StringBuilder dot = new StringBuilder();

        dot.append("digraph Usuarios {\n");
        dot.append("rankdir=LR;\n");
        dot.append("node [shape=record, style=filled, fillcolor=lightblue];\n");

        for (int i = 0; i < usuarios.size(); i++) {

            Usuario usuario = usuarios.get(i);

            dot.append("nodo").append(i)
                    .append(" [label=\"{ID: ")
                    .append(usuario.getId())
                    .append("|")
                    .append(usuario.getNombre())
                    .append(" ")
                    .append(usuario.getApellidos())
                    .append("}\"];\n");

            if (i < usuarios.size() - 1) {

                dot.append("nodo")
                        .append(i)
                        .append(" -> nodo")
                        .append(i + 1)
                        .append(";\n");
            }
        }

        dot.append("}\n");

        return dot.toString();
    }

    public void generarReporte(ListaUsuarios listaUsuarios) {

        try {

            String contenidoDot = generarDot(listaUsuarios);
            long timestamp = System.currentTimeMillis();
            String rutaDot = "reportes/usuarios_" + timestamp + ".dot";
            String rutaPng = "reportes/usuarios_" + timestamp + ".png";

            ultimaRutaGenerada = rutaPng;

            FileWriter writer = new FileWriter(rutaDot);

            writer.write(contenidoDot);

            writer.close();

            ProcessBuilder pb = new ProcessBuilder(
                    "dot",
                    "-Tpng",
                    rutaDot,
                    "-o",
                    rutaPng
            );

            pb.redirectErrorStream(true);

            Process process = pb.start();

            process.waitFor();

            File archivo = new File(rutaPng);

            System.out.println("Reporte generado:");
            System.out.println(archivo.getAbsolutePath());

        } catch (IOException | InterruptedException e) {

            e.printStackTrace();
        }
    }

    public String getUltimaRutaGenerada() {
        return ultimaRutaGenerada;
    }
}