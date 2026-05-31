import org.example.cargaarchivos.CargaClientesCSV;
import org.example.estructuras.avl.ArbolAVLClientes;
import org.junit.Test;

import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class CargaClientesTest {

    @Test
    public void debeCargarClientesDesdeCsv() throws IOException {
        String ruta = "test_clientes.csv";

        FileWriter writer = new FileWriter(ruta);
        writer.write("DPI;Nombre;Apellido;Teléfono;Dirección\n");
        writer.write("1234567890101;Carlos;Ramirez;5555-1111;Guatemala\n");
        writer.write("2234567890101;Maria;Lopez;5555-2222;Mixco\n");
        writer.close();

        ArbolAVLClientes arbol = new ArbolAVLClientes();

        CargaClientesCSV loader = new CargaClientesCSV();

        loader.cargarClientes(ruta, arbol);

        assertNotNull(arbol.buscar(1234567890101L));
        assertNotNull(arbol.buscar(2234567890101L));
    }
}