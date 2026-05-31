import org.example.cargaarchivos.CargaUsuariosCSV;
import org.example.estructuras.listas.ListaUsuarios;
import org.junit.Test;

import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class CargaUsuariosTest {

    @Test
    public void debeCargarUsuariosDesdeCsv() throws IOException {
        String ruta = "test_usuarios.csv";

        FileWriter writer = new FileWriter(ruta);
        writer.write("ID;Nombre;Apellido;Contraseña\n");
        writer.write("1;Carlos;Ramirez;1234\n");
        writer.write("2;Maria;Lopez;abcd\n");
        writer.close();

        ListaUsuarios lista = new ListaUsuarios();

        CargaUsuariosCSV loader = new CargaUsuariosCSV();

        loader.cargarUsuarios(ruta, lista);

        assertNotNull(lista.buscarPorId(1));
        assertNotNull(lista.buscarPorId(2));
    }
}