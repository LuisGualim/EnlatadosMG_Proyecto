package org.example.estructuras.avl;
import java.util.ArrayList;
import java.util.List;
import org.example.entity.Cliente;

public class ArbolAVLClientes {

    private NodoAVLCliente raiz;

    public void insertar(Cliente cliente) {
        raiz = insertarRecursivo(raiz, cliente);
    }

    private NodoAVLCliente insertarRecursivo(NodoAVLCliente nodo, Cliente cliente) {
        if (nodo == null) {
            return new NodoAVLCliente(cliente);
        }

        if (cliente.getCui() < nodo.getCliente().getCui()) {
            nodo.setIzquierda(insertarRecursivo(nodo.getIzquierda(), cliente));
        } else if (cliente.getCui() > nodo.getCliente().getCui()) {
            nodo.setDerecha(insertarRecursivo(nodo.getDerecha(), cliente));
        } else {
            return nodo;
        }

        actualizarAltura(nodo);

        int balance = obtenerBalance(nodo);

        if (balance > 1 && cliente.getCui() < nodo.getIzquierda().getCliente().getCui()) {
            return rotacionDerecha(nodo);
        }

        if (balance < -1 && cliente.getCui() > nodo.getDerecha().getCliente().getCui()) {
            return rotacionIzquierda(nodo);
        }

        if (balance > 1 && cliente.getCui() > nodo.getIzquierda().getCliente().getCui()) {
            nodo.setIzquierda(rotacionIzquierda(nodo.getIzquierda()));
            return rotacionDerecha(nodo);
        }

        if (balance < -1 && cliente.getCui() < nodo.getDerecha().getCliente().getCui()) {
            nodo.setDerecha(rotacionDerecha(nodo.getDerecha()));
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    public Cliente buscar(long cui) {
        NodoAVLCliente nodo = buscarRecursivo(raiz, cui);
        return nodo != null ? nodo.getCliente() : null;
    }

    private NodoAVLCliente buscarRecursivo(NodoAVLCliente nodo, long cui) {
        if (nodo == null || nodo.getCliente().getCui() == cui) {
            return nodo;
        }

        if (cui < nodo.getCliente().getCui()) {
            return buscarRecursivo(nodo.getIzquierda(), cui);
        }

        return buscarRecursivo(nodo.getDerecha(), cui);
    }

    private int altura(NodoAVLCliente nodo) {
        return nodo == null ? 0 : nodo.getAltura();
    }

    private void actualizarAltura(NodoAVLCliente nodo) {
        nodo.setAltura(1 + Math.max(
                altura(nodo.getIzquierda()),
                altura(nodo.getDerecha())
        ));
    }

    private int obtenerBalance(NodoAVLCliente nodo) {
        return nodo == null ? 0 : altura(nodo.getIzquierda()) - altura(nodo.getDerecha());
    }

    private NodoAVLCliente rotacionDerecha(NodoAVLCliente y) {
        NodoAVLCliente x = y.getIzquierda();
        NodoAVLCliente temp = x.getDerecha();

        x.setDerecha(y);
        y.setIzquierda(temp);

        actualizarAltura(y);
        actualizarAltura(x);

        return x;
    }

    private NodoAVLCliente rotacionIzquierda(NodoAVLCliente x) {
        NodoAVLCliente y = x.getDerecha();
        NodoAVLCliente temp = y.getIzquierda();

        y.setIzquierda(x);
        x.setDerecha(temp);

        actualizarAltura(x);
        actualizarAltura(y);

        return y;
    }

    public void mostrarInOrden() {
        mostrarInOrdenRecursivo(raiz);
    }

    private void mostrarInOrdenRecursivo(NodoAVLCliente nodo) {
        if (nodo != null) {
            mostrarInOrdenRecursivo(nodo.getIzquierda());
            System.out.println(nodo.getCliente());
            mostrarInOrdenRecursivo(nodo.getDerecha());
        }
    }

    public List<Cliente> obtenerTodos() {
        List<Cliente> clientes = new ArrayList<>();
        obtenerTodosInOrden(raiz, clientes);
        return clientes;
    }

    public boolean modificar(long cui, String nombre, String apellidos, String telefono, String direccion) {
        Cliente cliente = buscar(cui);

        if (cliente == null) {
            return false;
        }

        cliente.setNombre(nombre);
        cliente.setApellidos(apellidos);
        cliente.setTelefono(telefono);
        cliente.setDireccion(direccion);

        return true;
    }

    private void obtenerTodosInOrden(NodoAVLCliente nodo, List<Cliente> clientes) {
        if (nodo != null) {
            obtenerTodosInOrden(nodo.getIzquierda(), clientes);
            clientes.add(nodo.getCliente());
            obtenerTodosInOrden(nodo.getDerecha(), clientes);
        }
    }

    private NodoAVLCliente eliminarRecursivo(NodoAVLCliente nodo, long cui) {
        if (nodo == null) {
            return null;
        }

        if (cui < nodo.getCliente().getCui()) {
            nodo.setIzquierda(eliminarRecursivo(nodo.getIzquierda(), cui));
        } else if (cui > nodo.getCliente().getCui()) {
            nodo.setDerecha(eliminarRecursivo(nodo.getDerecha(), cui));
        } else {
            if (nodo.getIzquierda() == null || nodo.getDerecha() == null) {
                NodoAVLCliente temp = nodo.getIzquierda() != null ? nodo.getIzquierda() : nodo.getDerecha();

                if (temp == null) {
                    nodo = null;
                } else {
                    nodo = temp;
                }
            } else {
                NodoAVLCliente temp = obtenerNodoMinimo(nodo.getDerecha());
                nodo.setCliente(temp.getCliente());
                nodo.setDerecha(eliminarRecursivo(nodo.getDerecha(), temp.getCliente().getCui()));
            }
        }

        if (nodo == null) {
            return null;
        }

        actualizarAltura(nodo);

        int balance = obtenerBalance(nodo);

        if (balance > 1 && obtenerBalance(nodo.getIzquierda()) >= 0) {
            return rotacionDerecha(nodo);
        }

        if (balance > 1 && obtenerBalance(nodo.getIzquierda()) < 0) {
            nodo.setIzquierda(rotacionIzquierda(nodo.getIzquierda()));
            return rotacionDerecha(nodo);
        }

        if (balance < -1 && obtenerBalance(nodo.getDerecha()) <= 0) {
            return rotacionIzquierda(nodo);
        }

        if (balance < -1 && obtenerBalance(nodo.getDerecha()) > 0) {
            nodo.setDerecha(rotacionDerecha(nodo.getDerecha()));
            return rotacionIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVLCliente obtenerNodoMinimo(NodoAVLCliente nodo) {
        NodoAVLCliente actual = nodo;

        while (actual.getIzquierda() != null) {
            actual = actual.getIzquierda();
        }

        return actual;
    }

    public boolean eliminar(long cui) {
        if (buscar(cui) == null) {
            return false;
        }

        raiz = eliminarRecursivo(raiz, cui);
        return true;
    }

    public NodoAVLCliente getRaiz() {
        return raiz;
    }
}