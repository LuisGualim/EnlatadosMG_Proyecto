package org.example.estructuras.colas;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.Vehiculo;

public class ColaVehiculos {

    private NodoVehiculo frente;
    private NodoVehiculo fin;
    private int tamanio;

    public ColaVehiculos() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    public void encolar(Vehiculo vehiculo) {
        NodoVehiculo nuevo = new NodoVehiculo(vehiculo);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }

        tamanio++;
    }

    public Vehiculo desencolar() {
        if (estaVacia()) {
            return null;
        }

        Vehiculo vehiculo = frente.getVehiculo();
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        tamanio--;
        return vehiculo;
    }

    public Vehiculo verFrente() {
        if (estaVacia()) {
            return null;
        }

        return frente.getVehiculo();
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void mostrar() {
        NodoVehiculo actual = frente;

        while (actual != null) {
            System.out.println(actual.getVehiculo());
            actual = actual.getSiguiente();
        }
    }
    public List<Vehiculo> obtenerTodos() {
        List<Vehiculo> vehiculos = new ArrayList<>();

        NodoVehiculo actual = frente;

        while (actual != null) {
            vehiculos.add(actual.getVehiculo());
            actual = actual.getSiguiente();
        }

        return vehiculos;
    }
    public Vehiculo buscarPorPlaca(String placa) {
        NodoVehiculo actual = frente;

        while (actual != null) {
            if (actual.getVehiculo().getPlaca().equalsIgnoreCase(placa)) {
                return actual.getVehiculo();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public boolean modificar(String placa, String marca, String modelo, String color, int anio) {
        Vehiculo vehiculo = buscarPorPlaca(placa);

        if (vehiculo == null) {
            return false;
        }

        vehiculo.setMarca(marca);
        vehiculo.setModelo(modelo);
        vehiculo.setColor(color);
        vehiculo.setAnio(anio);

        return true;
    }

    public boolean eliminar(String placa) {

        if (estaVacia()) {
            return false;
        }

        if (frente.getVehiculo().getPlaca().equalsIgnoreCase(placa)) {

            frente = frente.getSiguiente();

            if (frente == null) {
                fin = null;
            }

            tamanio--;

            return true;
        }

        NodoVehiculo actual = frente;

        while (actual.getSiguiente() != null) {

            if (actual.getSiguiente()
                    .getVehiculo()
                    .getPlaca()
                    .equalsIgnoreCase(placa)) {

                actual.setSiguiente(
                        actual.getSiguiente().getSiguiente()
                );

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