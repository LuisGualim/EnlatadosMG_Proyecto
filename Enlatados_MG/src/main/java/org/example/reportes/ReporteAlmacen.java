package org.example.reportes;

import org.example.entity.CajaAlmacen;
import org.example.estructuras.pilas.PilaCajaAlmacen;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReporteAlmacen {

    public String generarDot(PilaCajaAlmacen pila) {
        List<CajaAlmacen> cajas = pila.obtenerTodos();

        StringBuilder dot = new StringBuilder();

        dot.append("digraph Almacen {\n");
        dot.append("rankdir=TB;\n");
        dot.append("node [shape=record, style=filled, fillcolor=lightyellow];\n");

        for (int i = 0; i < cajas.size(); i++) {
            CajaAlmacen caja = cajas.get(i);

            dot.append("nodo").append(i)
                    .append(" [label=\"{Caja ")
                    .append(caja.getCorrelativo())
                    .append("|Fecha: ")
                    .append(caja.getFechaIngreso())
                    .append("}\"];\n");

            if (i < cajas.size() - 1) {
                dot.append("nodo").append(i)
                        .append(" -> nodo").append(i + 1)
                        .append(";\n");
            }
        }

        dot.append("}\n");

        return dot.toString();
    }

    public void generarReporte(PilaCajaAlmacen pila) {
        try {
            long timestamp = System.currentTimeMillis();

            String rutaDot = "almacen_" + timestamp + ".dot";
            String rutaPng = "reportes/Almacen_" + timestamp + ".png";

            ultimaRutaGenerada = rutaPng;

            FileWriter writer = new FileWriter(rutaDot);
            writer.write(generarDot(pila));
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

            System.out.println("Reporte almacén generado:");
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