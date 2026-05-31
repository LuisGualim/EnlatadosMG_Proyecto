package org.example.reportes;

import org.example.entity.Repartidor;
import org.example.estructuras.colas.ColaRepartidores;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReporteRepartidores {

    public String generarDot(ColaRepartidores cola) {
        List<Repartidor> repartidores = cola.obtenerTodos();

        StringBuilder dot = new StringBuilder();

        dot.append("digraph Repartidores {\n");
        dot.append("rankdir=LR;\n");
        dot.append("node [shape=record, style=filled, fillcolor=lightcyan];\n");

        for (int i = 0; i < repartidores.size(); i++) {
            Repartidor r = repartidores.get(i);

            dot.append("nodo").append(i)
                    .append(" [label=\"{CUI: ")
                    .append(r.getCui())
                    .append("|")
                    .append(r.getNombre())
                    .append(" ")
                    .append(r.getApellidos())
                    .append("|Licencia: ")
                    .append(r.getLicencia())
                    .append("}\"];\n");

            if (i < repartidores.size() - 1) {
                dot.append("nodo").append(i)
                        .append(" -> nodo").append(i + 1)
                        .append(";\n");
            }
        }

        dot.append("}\n");
        return dot.toString();
    }

    public void generarReporte(ColaRepartidores cola) {
        try {
            long timestamp = System.currentTimeMillis();

            String rutaDot = "repartidores_" + timestamp + ".dot";
            String rutaPng = "reportes/repartidores_" + timestamp + ".png";

            ultimaRutaGenerada = rutaPng;

            FileWriter writer = new FileWriter(rutaDot);
            writer.write(generarDot(cola));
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

            System.out.println("Reporte repartidores generado:");
            System.out.println(archivo.getAbsolutePath());

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
    private String ultimaRutaGenerada;

    public String getUltimaRutaGenerada() {
        return ultimaRutaGenerada;
    }
}