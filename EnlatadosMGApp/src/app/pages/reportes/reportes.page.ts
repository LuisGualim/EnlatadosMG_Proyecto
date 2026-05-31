import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../services/api.service';

import {
  IonBackButton,
  IonButton,
  IonButtons,
  IonCard,
  IonCardContent,
  IonCardHeader,
  IonCardTitle,
  IonContent,
  IonHeader,
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

interface ReporteVista {
  id: string;
  titulo: string;
  descripcion: string;
  ruta: string;
  imagenUrl: string;
}

@Component({
  selector: 'app-reportes',
  templateUrl: './reportes.page.html',
  styleUrls: ['./reportes.page.scss'],
  standalone: true,
  imports: [
    CommonModule,

    IonHeader,
    IonToolbar,
    IonTitle,
    IonContent,
    IonButton,
    IonButtons,
    IonBackButton,
    IonCard,
    IonCardHeader,
    IonCardTitle,
    IonCardContent,
  ]
})
export class ReportesPage {

  reportes: ReporteVista[] = [
    {
      id: 'usuarios',
      titulo: 'Reporte de usuarios',
      descripcion: 'Representación de la lista enlazada de usuarios.',
      ruta: 'usuarios',
      imagenUrl: ''
    },
    {
      id: 'clientes-avl',
      titulo: 'Reporte de clientes AVL',
      descripcion: 'Representación del árbol AVL de clientes.',
      ruta: 'clientes-avl',
      imagenUrl: ''
    },
    {
      id: 'almacen',
      titulo: 'Reporte de almacén',
      descripcion: 'Representación de la pila de cajas del almacén.',
      ruta: 'almacen',
      imagenUrl: ''
    },
    {
      id: 'repartidores',
      titulo: 'Reporte de repartidores',
      descripcion: 'Representación de la cola de repartidores.',
      ruta: 'repartidores',
      imagenUrl: ''
    },
    {
      id: 'vehiculos',
      titulo: 'Reporte de vehículos',
      descripcion: 'Representación de la cola de vehículos.',
      ruta: 'vehiculos',
      imagenUrl: ''
    },
    {
      id: 'pedidos',
      titulo: 'Reporte de pedidos',
      descripcion: 'Representación de la lista enlazada de pedidos.',
      ruta: 'pedidos',
      imagenUrl: ''
    }
  ];

  cargandoReporte = '';
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  generarReporte(reporte: ReporteVista) {
    this.mensaje = '';
    this.error = '';
    this.cargandoReporte = reporte.id;

    let peticion;

    switch (reporte.id) {
      case 'usuarios':
        peticion = this.apiService.generarReporteUsuarios();
        break;

      case 'clientes-avl':
        peticion = this.apiService.generarReporteClientesAVL();
        break;

      case 'almacen':
        peticion = this.apiService.generarReporteAlmacen();
        break;

      case 'repartidores':
        peticion = this.apiService.generarReporteRepartidores();
        break;

      case 'vehiculos':
        peticion = this.apiService.generarReporteVehiculos();
        break;

      case 'pedidos':
        peticion = this.apiService.generarReportePedidos();
        break;

      default:
        this.error = 'Reporte no válido.';
        this.cargandoReporte = '';
        return;
    }

    peticion.subscribe({
      next: (respuesta: string) => {
        this.mensaje = respuesta;
        reporte.imagenUrl = this.apiService.obtenerUrlReporte(reporte.ruta);
        this.cargandoReporte = '';
      },
      error: (err) => {
        this.error = err.error || 'No se pudo generar el reporte.';
        this.cargandoReporte = '';
      }
    });
  }

  generarTodos() {
    for (const reporte of this.reportes) {
      this.generarReporte(reporte);
    }
  }

  abrirReporte(reporte: ReporteVista) {
    if (!reporte.imagenUrl) {
      this.error = 'Primero debe generar el reporte.';
      return;
    }

    window.open(reporte.imagenUrl, '_blank');
  }

  estaCargando(reporte: ReporteVista): boolean {
    return this.cargandoReporte === reporte.id;
  }
}