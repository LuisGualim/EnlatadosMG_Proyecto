import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Cliente, Pedido, CrearPedido } from '../../services/api.service';

import {
  IonBackButton,
  IonBadge,
  IonButton,
  IonButtons,
  IonCard,
  IonCardContent,
  IonCardHeader,
  IonCardTitle,
  IonContent,
  IonHeader,
  IonInput,
  IonItem,
  IonLabel,
  IonSelect,
  IonSelectOption,
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

interface PedidoFormulario {
  departamentoOrigen: string;
  departamentoDestino: string;
  cuiCliente: number | null;
  cantidadCajas: number | null;
}

@Component({
  selector: 'app-pedidos',
  templateUrl: './pedidos.page.html',
  styleUrls: ['./pedidos.page.scss'],
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,

    IonHeader,
    IonToolbar,
    IonTitle,
    IonContent,
    IonButton,
    IonButtons,
    IonBackButton,
    IonItem,
    IonInput,
    IonCard,
    IonCardHeader,
    IonCardTitle,
    IonCardContent,
    IonSelect,
    IonSelectOption,
    IonBadge
  ]
})
export class PedidosPage implements OnInit {

  pedidos: Pedido[] = [];
  clientes: Cliente[] = [];

  totalCajas = 0;
  cantidadAgregarCajas: number | null = null;

  formulario: PedidoFormulario = this.nuevoFormulario();

  cargando = false;
  guardando = false;
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  ngOnInit() {
    this.cargarDatos();
  }

  ionViewWillEnter() {
    this.cargarDatos();
  }

  nuevoFormulario(): PedidoFormulario {
    return {
      departamentoOrigen: '',
      departamentoDestino: '',
      cuiCliente: null,
      cantidadCajas: null
    };
  }

  cargarDatos() {
    this.mensaje = '';
    this.error = '';

    this.cargarClientes();
    this.cargarPedidos();
    this.cargarTotalCajas();
  }

  cargarClientes() {
    this.apiService.obtenerClientes().subscribe({
      next: (clientes) => {
        this.clientes = clientes;
      },
      error: () => {
        this.error = 'No se pudieron cargar los clientes.';
      }
    });
  }

  cargarPedidos() {
    this.cargando = true;

    this.apiService.obtenerPedidos().subscribe({
      next: (pedidos) => {
        this.pedidos = pedidos;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los pedidos. Verifica que el backend esté encendido.';
        this.cargando = false;
      }
    });
  }

  cargarTotalCajas() {
    this.apiService.obtenerTotalCajas().subscribe({
      next: (total) => {
        this.totalCajas = total;
      },
      error: () => {
        this.totalCajas = 0;
      }
    });
  }

  crearPedido() {
    this.mensaje = '';
    this.error = '';

    if (
      !this.formulario.departamentoOrigen.trim() ||
      !this.formulario.departamentoDestino.trim() ||
      !this.formulario.cuiCliente ||
      !this.formulario.cantidadCajas
    ) {
      this.error = 'Debe completar todos los campos del pedido.';
      return;
    }

    if (this.formulario.cantidadCajas <= 0) {
      this.error = 'La cantidad de cajas debe ser mayor a 0.';
      return;
    }

    if (this.formulario.cantidadCajas > this.totalCajas) {
      this.error = 'No hay suficientes cajas en el almacén.';
      return;
    }

    const nuevoPedido: CrearPedido = {
      departamentoOrigen: this.formulario.departamentoOrigen.trim(),
      departamentoDestino: this.formulario.departamentoDestino.trim(),
      cuiCliente: Number(this.formulario.cuiCliente),
      cantidadCajas: Number(this.formulario.cantidadCajas)
    };

    this.guardando = true;

    this.apiService.crearPedido(nuevoPedido).subscribe({
      next: (pedido) => {
        this.mensaje = `Pedido #${pedido.numeroPedido} creado correctamente.`;
        this.formulario = this.nuevoFormulario();
        this.guardando = false;
        this.cargarDatos();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo crear el pedido. Verifica que exista cliente, repartidor, vehículo y cajas disponibles.';
        this.guardando = false;
      }
    });
  }

  completarPedido(pedido: Pedido) {
    const confirmar = confirm(`¿Desea completar el pedido #${pedido.numeroPedido}?`);

    if (!confirmar) {
      return;
    }

    this.apiService.completarPedido(pedido.numeroPedido).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargarDatos();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo completar el pedido.';
      }
    });
  }

  agregarCajasAlmacen() {
    this.mensaje = '';
    this.error = '';

    if (!this.cantidadAgregarCajas || this.cantidadAgregarCajas <= 0) {
      this.error = 'Debe ingresar una cantidad válida de cajas.';
      return;
    }

    this.apiService.agregarCajas(Number(this.cantidadAgregarCajas)).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cantidadAgregarCajas = null;
        this.cargarTotalCajas();
      },
      error: (err) => {
        this.error = err.error || 'No se pudieron agregar cajas al almacén.';
      }
    });
  }

  colorEstado(estado: string): string {
    if (estado && estado.toLowerCase() === 'completado') {
      return 'success';
    }

    return 'warning';
  }

  esPedidoPendiente(pedido: Pedido): boolean {
    return pedido.estado?.toLowerCase() === 'pendiente';
  }
}