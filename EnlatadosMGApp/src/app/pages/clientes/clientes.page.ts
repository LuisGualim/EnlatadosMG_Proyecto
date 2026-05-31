import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Cliente } from '../../services/api.service';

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
  IonInput,
  IonItem,
  IonLabel,
  IonList,
  IonText,
  IonTextarea,
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

interface ClienteFormulario {
  cui: number | null;
  nombre: string;
  apellidos: string;
  telefono: string;
  direccion: string;
}

@Component({
  selector: 'app-clientes',
  templateUrl: './clientes.page.html',
  styleUrls: ['./clientes.page.scss'],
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
    IonLabel,
    IonList,
    IonCard,
    IonCardHeader,
    IonCardTitle,
    IonCardContent,
    IonText,
    IonTextarea
  ]
})
export class ClientesPage implements OnInit {

  clientes: Cliente[] = [];

  formulario: ClienteFormulario = this.nuevoFormulario();

  editando = false;
  cargando = false;
  cargandoCsv = false;
  nombreArchivoCsv = '';
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  ngOnInit() {
    this.cargarClientes();
  }

  ionViewWillEnter() {
    this.cargarClientes();
  }

  nuevoFormulario(): ClienteFormulario {
    return {
      cui: null,
      nombre: '',
      apellidos: '',
      telefono: '',
      direccion: ''
    };
  }

  cargarClientes() {
    this.cargando = true;
    this.mensaje = '';
    this.error = '';

    this.apiService.obtenerClientes().subscribe({
      next: (clientes) => {
        this.clientes = clientes;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los clientes. Verifica que el backend esté encendido.';
        this.cargando = false;
      }
    });
  }

  guardarCliente() {
    this.mensaje = '';
    this.error = '';

    if (
      !this.formulario.cui ||
      !this.formulario.nombre.trim() ||
      !this.formulario.apellidos.trim() ||
      !this.formulario.telefono.trim() ||
      !this.formulario.direccion.trim()
    ) {
      this.error = 'Debe completar todos los campos.';
      return;
    }

    const cliente: Cliente = {
      cui: Number(this.formulario.cui),
      nombre: this.formulario.nombre,
      apellidos: this.formulario.apellidos,
      telefono: this.formulario.telefono,
      direccion: this.formulario.direccion
    };

    if (this.editando) {
      this.apiService.modificarCliente(cliente.cui, cliente).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.cancelarEdicion();
          this.cargarClientes();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo modificar el cliente.';
        }
      });
    } else {
      this.apiService.crearCliente(cliente).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.formulario = this.nuevoFormulario();
          this.cargarClientes();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo crear el cliente.';
        }
      });
    }
  }

  editarCliente(cliente: Cliente) {
    this.editando = true;
    this.mensaje = '';
    this.error = '';

    this.formulario = {
      cui: cliente.cui,
      nombre: cliente.nombre,
      apellidos: cliente.apellidos,
      telefono: cliente.telefono,
      direccion: cliente.direccion
    };
  }

  cancelarEdicion() {
    this.editando = false;
    this.formulario = this.nuevoFormulario();
  }

  eliminarCliente(cui: number) {
    const confirmar = confirm('¿Está seguro de eliminar este cliente?');

    if (!confirmar) {
      return;
    }

    this.apiService.eliminarCliente(cui).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargarClientes();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo eliminar el cliente.';
      }
    });
  }

  cargarCsvClientes(event: Event) {
  this.mensaje = '';
  this.error = '';

  const input = event.target as HTMLInputElement;

  if (!input.files || input.files.length === 0) {
    this.error = 'Debe seleccionar un archivo CSV.';
    return;
  }

  const file = input.files[0];
  this.nombreArchivoCsv = file.name;

  if (!file.name.toLowerCase().endsWith('.csv')) {
    this.error = 'El archivo debe tener extensión .csv.';
    this.nombreArchivoCsv = '';
    input.value = '';
    return;
  }

  this.cargandoCsv = true;

  this.apiService.cargarClientesCsv(file).subscribe({
    next: (respuesta) => {
      this.mensaje = respuesta;
      this.cargandoCsv = false;
      this.cargarClientes();
      input.value = '';
    },
    error: (err) => {
      this.error = err.error || 'No se pudo cargar el archivo CSV.';
      this.cargandoCsv = false;
      input.value = '';
    }
  });
}
}