package org.example.reportes;

import org.example.estructuras.avl.ArbolAVLClientes;
import org.example.estructuras.avl.NodoAVLCliente;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ReporteClientesAVL {

    public String generarDot(ArbolAVLClientes arbol) {

        StringBuilder dot = new StringBuilder();

        dot.append("digraph AVL {\n");
        dot.append("node [shape=circle, style=filled, fillcolor=lightgreen];\n");

        recorrer(dot, arbol.getRaiz());

        dot.append("}\n");

        return dot.toString();
    }

    private void recorrer(StringBuilder dot, NodoAVLCliente nodo) {

        if (nodo == null) {
            return;
        }

        dot.append("\"")
                .append(nodo.getCliente().getCui())
                .append("\\n")
                .append(nodo.getCliente().getNombre())
                .append("\";\n");

        if (nodo.getIzquierda() != null) {

            dot.append("\"")
                    .append(nodo.getCliente().getCui())
                    .append("\\n")
                    .append(nodo.getCliente().getNombre())
                    .append("\" -> \"")
                    .append(nodo.getIzquierda().getCliente().getCui())
                    .append("\\n")
                    .append(nodo.getIzquierda().getCliente().getNombre())
                    .append("\";\n");
        }

        if (nodo.getDerecha() != null) {

            dot.append("\"")
                    .append(nodo.getCliente().getCui())
                    .append("\\n")
                    .append(nodo.getCliente().getNombre())
                    .append("\" -> \"")
                    .append(nodo.getDerecha().getCliente().getCui())
                    .append("\\n")
                    .append(nodo.getDerecha().getCliente().getNombre())
                    .append("\";\n");
        }

        recorrer(dot, nodo.getIzquierda());
        recorrer(dot, nodo.getDerecha());
    }

    public void generarReporte(ArbolAVLClientes arbol) {

        try {

            long timestamp = System.currentTimeMillis();

            String rutaDot = "clientesAVL_" + timestamp + ".dot";
            String rutaPng = "reportes/clientesAVL_" + timestamp + ".png";

            ultimaRutaGenerada = rutaPng;

            String contenido = generarDot(arbol);

            FileWriter writer = new FileWriter(rutaDot);

            writer.write(contenido);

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

            System.out.println("Reporte AVL generado:");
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