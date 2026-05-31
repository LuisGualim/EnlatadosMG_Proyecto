package org.example.reportes;

import org.example.entity.Vehiculo;
import org.example.estructuras.colas.ColaVehiculos;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReporteVehiculos {

    public String generarDot(ColaVehiculos cola) {
        List<Vehiculo> vehiculos = cola.obtenerTodos();

        StringBuilder dot = new StringBuilder();

        dot.append("digraph Vehiculos {\n");
        dot.append("rankdir=LR;\n");
        dot.append("node [shape=record, style=filled, fillcolor=lightgray];\n");

        for (int i = 0; i < vehiculos.size(); i++) {
            Vehiculo v = vehiculos.get(i);

            dot.append("nodo").append(i)
                    .append(" [label=\"{Placa: ")
                    .append(v.getPlaca())
                    .append("|")
                    .append(v.getMarca())
                    .append(" ")
                    .append(v.getModelo())
                    .append("|Color: ")
                    .append(v.getColor())
                    .append("|Año: ")
                    .append(v.getAnio())
                    .append("}\"];\n");

            if (i < vehiculos.size() - 1) {
                dot.append("nodo").append(i)
                        .append(" -> nodo").append(i + 1)
                        .append(";\n");
            }
        }

        dot.append("}\n");
        return dot.toString();
    }

    public void generarReporte(ColaVehiculos cola) {
        try {
            long timestamp = System.currentTimeMillis();

            String rutaDot = "vehiculos_" + timestamp + ".dot";
            String rutaPng = "reportes/vehiculos_" + timestamp + ".png";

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

            System.out.println("Reporte vehículos generado:");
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