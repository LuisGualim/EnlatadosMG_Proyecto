import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Usuario } from '../models/usuario';
import { Observable } from 'rxjs';

export interface Cliente {
  cui: number;
  nombre: string;
  apellidos: string;
  telefono: string;
  direccion: string;
}

export interface Repartidor {
  cui: number;
  nombre: string;
  apellidos: string;
  licencia: string;
  telefono: string;
}

export interface Vehiculo {
  placa: string;
  marca: string;
  modelo: string;
  color: string;
  anio: number;
}

export interface CrearPedido {
  departamentoOrigen: string;
  departamentoDestino: string;
  cuiCliente: number;
  cantidadCajas: number;
}

export interface CajaPedido {
  correlativo: number;
  fechaIngreso: string;
}

export interface Pedido {
  numeroPedido: number;
  departamentoOrigen: string;
  departamentoDestino: string;
  fechaHoraInicio: string;
  cliente: Cliente;
  repartidor: Repartidor;
  vehiculo: Vehiculo;
  numeroCajas: number;
  estado: string;
  cajas?: CajaPedido[];
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  public API_URL = 'http://192.168.0.9:8080'; // Se debe cambiar por la IP del equipo donde se ejecuta el backend
  // public API_URL = 'http://localhost:8080'; // Se utiliza para pruebas locales
  
  constructor(private http: HttpClient) { }

  login(id: number, password: string): Observable<Usuario> {
    return this.http.post<Usuario>(`${this.API_URL}/auth/login`, {
      id,
      password
    });
  }

  verPerfil(id: number): Observable<Usuario> {
  return this.http.get<Usuario>(`${this.API_URL}/auth/perfil/${id}`);
}

  obtenerClientes(): Observable<Cliente[]> {
    return this.http.get<Cliente[]>(`${this.API_URL}/clientes`);
  }

  obtenerCliente(cui: number): Observable<Cliente> {
    return this.http.get<Cliente>(`${this.API_URL}/clientes/${cui}`);
  }

  crearCliente(cliente: Cliente): Observable<string> {
    return this.http.post(`${this.API_URL}/clientes`, cliente, {
      responseType: 'text'
    });
  }

  modificarCliente(cui: number, cliente: Cliente): Observable<string> {
    return this.http.put(`${this.API_URL}/clientes/${cui}`, cliente, {
      responseType: 'text'
    });
  }

  eliminarCliente(cui: number): Observable<string> {
    return this.http.delete(`${this.API_URL}/clientes/${cui}`, {
      responseType: 'text'
    });
  }

  cargarClientesCsv(file: File): Observable<string> {
  const formData = new FormData();
  formData.append('file', file);

  return this.http.post(`${this.API_URL}/clientes/cargar-csv`, formData, {
    responseType: 'text'
  });
}

obtenerRepartidores(): Observable<Repartidor[]> {
  return this.http.get<Repartidor[]>(`${this.API_URL}/repartidores`);
}

obtenerRepartidor(cui: number): Observable<Repartidor> {
  return this.http.get<Repartidor>(`${this.API_URL}/repartidores/${cui}`);
}

obtenerSiguienteRepartidor(): Observable<Repartidor> {
  return this.http.get<Repartidor>(`${this.API_URL}/repartidores/siguiente`);
}

crearRepartidor(repartidor: Repartidor): Observable<string> {
  return this.http.post(`${this.API_URL}/repartidores`, repartidor, {
    responseType: 'text'
  });
}

modificarRepartidor(cui: number, repartidor: Repartidor): Observable<string> {
  return this.http.put(`${this.API_URL}/repartidores/${cui}`, repartidor, {
    responseType: 'text'
  });
}

eliminarRepartidor(cui: number): Observable<string> {
  return this.http.delete(`${this.API_URL}/repartidores/${cui}`, {
    responseType: 'text'
  });
}

obtenerVehiculos(): Observable<Vehiculo[]> {
  return this.http.get<Vehiculo[]>(`${this.API_URL}/vehiculos`);
}

obtenerVehiculo(placa: string): Observable<Vehiculo> {
  return this.http.get<Vehiculo>(`${this.API_URL}/vehiculos/${placa}`);
}

obtenerSiguienteVehiculo(): Observable<Vehiculo> {
  return this.http.get<Vehiculo>(`${this.API_URL}/vehiculos/siguiente`);
}

crearVehiculo(vehiculo: Vehiculo): Observable<string> {
  return this.http.post(`${this.API_URL}/vehiculos`, vehiculo, {
    responseType: 'text'
  });
}

modificarVehiculo(placa: string, vehiculo: Vehiculo): Observable<string> {
  return this.http.put(`${this.API_URL}/vehiculos/${placa}`, vehiculo, {
    responseType: 'text'
  });
}

eliminarVehiculo(placa: string): Observable<string> {
  return this.http.delete(`${this.API_URL}/vehiculos/${placa}`, {
    responseType: 'text'
  });
}

obtenerPedidos(): Observable<Pedido[]> {
  return this.http.get<Pedido[]>(`${this.API_URL}/pedidos`);
}

obtenerPedido(numeroPedido: number): Observable<Pedido> {
  return this.http.get<Pedido>(`${this.API_URL}/pedidos/${numeroPedido}`);
}

crearPedido(pedido: CrearPedido): Observable<Pedido> {
  return this.http.post<Pedido>(`${this.API_URL}/pedidos`, pedido);
}

completarPedido(numeroPedido: number): Observable<string> {
  return this.http.put(`${this.API_URL}/pedidos/${numeroPedido}/completar`, null, {
    responseType: 'text'
  });
}

obtenerTotalCajas(): Observable<number> {
  return this.http.get<number>(`${this.API_URL}/almacen/cajas/total`);
}

agregarCajas(cantidad: number): Observable<string> {
  return this.http.post(`${this.API_URL}/almacen/cajas`, { cantidad }, {
    responseType: 'text'
  });
}

generarReporteUsuarios(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/usuarios`, {
    responseType: 'text'
  });
}

generarReporteClientesAVL(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/clientes-avl`, {
    responseType: 'text'
  });
}

generarReporteAlmacen(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/almacen`, {
    responseType: 'text'
  });
}

generarReporteRepartidores(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/repartidores`, {
    responseType: 'text'
  });
}

generarReporteVehiculos(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/vehiculos`, {
    responseType: 'text'
  });
}

generarReportePedidos(): Observable<string> {
  return this.http.get(`${this.API_URL}/reportes/pedidos`, {
    responseType: 'text'
  });
}

obtenerUrlReporte(ruta: string): string {
  return `${this.API_URL}/reportes/${ruta}/ver?t=${new Date().getTime()}`;
}

cargarRepartidoresCsv(file: File): Observable<string> {
  const formData = new FormData();
  formData.append('file', file);

  return this.http.post(`${this.API_URL}/repartidores/cargar-csv`, formData, {
    responseType: 'text'
  });
}

cargarVehiculosCsv(file: File): Observable<string> {
  const formData = new FormData();
  formData.append('file', file);

  return this.http.post(`${this.API_URL}/vehiculos/cargar-csv`, formData, {
    responseType: 'text'
  });
}

obtenerUsuarios(): Observable<Usuario[]> {
  return this.http.get<Usuario[]>(`${this.API_URL}/usuarios`);
}

obtenerUsuario(id: number): Observable<Usuario> {
  return this.http.get<Usuario>(`${this.API_URL}/usuarios/${id}`);
}

crearUsuario(usuario: Usuario): Observable<string> {
  return this.http.post(`${this.API_URL}/usuarios`, usuario, {
    responseType: 'text'
  });
}

modificarUsuario(id: number, usuario: Usuario): Observable<string> {
  return this.http.put(`${this.API_URL}/usuarios/${id}`, usuario, {
    responseType: 'text'
  });
}

eliminarUsuario(id: number): Observable<string> {
  return this.http.delete(`${this.API_URL}/usuarios/${id}`, {
    responseType: 'text'
  });
}

cargarUsuariosCsv(file: File): Observable<string> {
  const formData = new FormData();
  formData.append('file', file);

  return this.http.post(`${this.API_URL}/usuarios/cargar-csv`, formData, {
    responseType: 'text'
  });
}

}