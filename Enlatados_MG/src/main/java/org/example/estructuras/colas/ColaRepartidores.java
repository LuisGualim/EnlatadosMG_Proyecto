package org.example.estructuras.colas;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.Repartidor;

public class ColaRepartidores {

    private NodoRepartidor frente;
    private NodoRepartidor fin;
    private int tamanio;

    public ColaRepartidores() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    public void encolar(Repartidor repartidor) {
        NodoRepartidor nuevo = new NodoRepartidor(repartidor);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }

        tamanio++;
    }

    public Repartidor desencolar() {
        if (estaVacia()) {
            return null;
        }

        Repartidor repartidor = frente.getRepartidor();
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        tamanio--;
        return repartidor;
    }

    public Repartidor verFrente() {
        if (estaVacia()) {
            return null;
        }

        return frente.getRepartidor();
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void mostrar() {
        NodoRepartidor actual = frente;

        while (actual != null) {
            System.out.println(actual.getRepartidor());
            actual = actual.getSiguiente();
        }
    }
    public List<Repartidor> obtenerTodos() {
        List<Repartidor> repartidores = new ArrayList<>();

        NodoRepartidor actual = frente;

        while (actual != null) {
            repartidores.add(actual.getRepartidor());
            actual = actual.getSiguiente();
        }

        return repartidores;
    }

    public Repartidor buscarPorCui(long cui) {
        NodoRepartidor actual = frente;

        while (actual != null) {
            if (actual.getRepartidor().getCui() == cui) {
                return actual.getRepartidor();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public boolean modificar(long cui, String nombre, String apellidos, String licencia, String telefono) {
        Repartidor repartidor = buscarPorCui(cui);

        if (repartidor == null) {
            return false;
        }

        repartidor.setNombre(nombre);
        repartidor.setApellidos(apellidos);
        repartidor.setLicencia(licencia);
        repartidor.setTelefono(telefono);

        return true;
    }

    public boolean eliminar(long cui) {
        if (estaVacia()) {
            return false;
        }

        if (frente.getRepartidor().getCui() == cui) {
            frente = frente.getSiguiente();

            if (frente == null) {
                fin = null;
            }

            tamanio--;
            return true;
        }

        NodoRepartidor actual = frente;

        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getRepartidor().getCui() == cui) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());

                if (actual.getSiguiente() == null) {
                    fin = actual;
                }

                tamanio--;
                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }
}