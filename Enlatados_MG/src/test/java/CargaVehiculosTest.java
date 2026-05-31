import org.example.cargaarchivos.CargaVehiculosCSV;
import org.example.estructuras.colas.ColaVehiculos;
import org.junit.Test;

import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class CargaVehiculosTest {

    @Test
    public void debeCargarVehiculosDesdeCsv() throws IOException {

        String ruta = "test_vehiculos.csv";

        FileWriter writer = new FileWriter(ruta);

        writer.write("Placa;Marca;Modelo;Color;Año\n");
        writer.write("P001ABC;Toyota;Hilux;Blanco;2020\n");
        writer.write("P002DEF;Nissan;Frontier;Gris;2021\n");

        writer.close();

        ColaVehiculos cola = new ColaVehiculos();

        CargaVehiculosCSV loader = new CargaVehiculosCSV();

        loader.cargarVehiculos(ruta, cola);

        assertEquals(2, cola.getTamanio());

        assertEquals(
                "P001ABC",
                cola.verFrente().getPlaca()
        );
    }
}