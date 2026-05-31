package org.example.api.service;

import org.example.cargaarchivos.*;
import org.example.estructuras.avl.*;
import org.example.estructuras.colas.*;
import org.example.estructuras.listas.*;
import org.example.estructuras.pilas.*;
import org.springframework.stereotype.Service;

@Service
public class Services {

    private final ListaUsuarios listaUsuarios = new ListaUsuarios();
    private final PilaCajaAlmacen pilaCajaAlmacen = new PilaCajaAlmacen();
    private final ArbolAVLClientes arbolClientes = new ArbolAVLClientes();
    private final ColaRepartidores colaRepartidores = new ColaRepartidores();
    private final ColaVehiculos colaVehiculos = new ColaVehiculos();
    private final ListaPedidos listaPedidos = new ListaPedidos();

    public Services() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        new CargaUsuariosCSV().cargarUsuarios("usuarios.csv", listaUsuarios);
        new CargaClientesCSV().cargarClientes("clientes.csv", arbolClientes);
        new CargaRepartidoresCSV().cargarRepartidores("repartidores.csv", colaRepartidores);
        new CargaVehiculosCSV().cargarVehiculos("vehiculos.csv", colaVehiculos);

        pilaCajaAlmacen.cargarCajasIniciales(20);
    }

    public ListaUsuarios getListaUsuarios() {
        return listaUsuarios;
    }

    public PilaCajaAlmacen getPilaCajaAlmacen() {
        return pilaCajaAlmacen;
    }

    public ArbolAVLClientes getArbolClientes() {
        return arbolClientes;
    }

    public ColaRepartidores getColaRepartidores() {
        return colaRepartidores;
    }

    public ColaVehiculos getColaVehiculos() {
        return colaVehiculos;
    }

    public ListaPedidos getListaPedidos() {
        return listaPedidos;
    }
}