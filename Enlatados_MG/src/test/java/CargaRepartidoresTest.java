import org.example.cargaarchivos.CargaRepartidoresCSV;
import org.example.estructuras.colas.ColaRepartidores;
import org.junit.Test;

import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class CargaRepartidoresTest {

    @Test
    public void debeCargarRepartidoresDesdeCsv() throws IOException {
        String ruta = "test_repartidores.csv";

        FileWriter writer = new FileWriter(ruta);
        writer.write("DPI;Nombre;Apellido;Licencia;Teléfono\n");
        writer.write("1234567890101;Carlos;Ramirez;A;5555-1111\n");
        writer.write("2234567890101;Maria;Lopez;B;5555-2222\n");
        writer.close();

        ColaRepartidores cola = new ColaRepartidores();

        CargaRepartidoresCSV loader = new CargaRepartidoresCSV();

        loader.cargarRepartidores(ruta, cola);

        assertEquals(2, cola.getTamanio());
        assertEquals(1234567890101L, cola.verFrente().getCui());
    }
}