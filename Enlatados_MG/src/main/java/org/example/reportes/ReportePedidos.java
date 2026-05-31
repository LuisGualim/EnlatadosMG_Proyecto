package org.example.reportes;

import org.example.entity.Pedido;
import org.example.estructuras.listas.ListaPedidos;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportePedidos {

    public String generarDot(ListaPedidos listaPedidos) {

        List<Pedido> pedidos = listaPedidos.obtenerTodos();

        StringBuilder dot = new StringBuilder();

        dot.append("digraph Pedidos {\n");
        dot.append("rankdir=TB;\n");
        dot.append("node [shape=record, style=filled, fillcolor=lightpink];\n");

        for (int i = 0; i < pedidos.size(); i++) {

            Pedido pedido = pedidos.get(i);

            dot.append("nodo").append(i)
                    .append(" [label=\"{Pedido: ")
                    .append(pedido.getNumeroPedido())
                    .append("|Cliente: ")
                    .append(pedido.getCliente().getNombre())
                    .append("|Repartidor: ")
                    .append(pedido.getRepartidor().getNombre())
                    .append("|Vehículo: ")
                    .append(pedido.getVehiculo().getPlaca())
                    .append("|Cajas: ")
                    .append(pedido.getNumeroCajas())
                    .append("|Estado: ")
                    .append(pedido.getEstado())
                    .append("}\"];\n");

            if (i < pedidos.size() - 1) {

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

    public void generarReporte(ListaPedidos listaPedidos) {

        try {

            long timestamp = System.currentTimeMillis();

            String rutaDot = "pedidos_" + timestamp + ".dot";
            String rutaPng = "reportes/pedidos_" + timestamp + ".png";

            ultimaRutaGenerada = rutaPng;

            FileWriter writer = new FileWriter(rutaDot);

            writer.write(generarDot(listaPedidos));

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

            System.out.println("Reporte pedidos generado:");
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