import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Repartidor } from '../../services/api.service';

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
  IonSelect,
  IonSelectOption,
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

interface RepartidorFormulario {
  cui: number | null;
  nombre: string;
  apellidos: string;
  licencia: string;
  telefono: string;
}

@Component({
  selector: 'app-repartidores',
  templateUrl: './repartidores.page.html',
  styleUrls: ['./repartidores.page.scss'],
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
    IonSelectOption
  ]
})
export class RepartidoresPage implements OnInit {

  repartidores: Repartidor[] = [];

  formulario: RepartidorFormulario = this.nuevoFormulario();

  editando = false;
  cargando = false;
  cargandoCsv = false;
  nombreArchivoCsv = '';
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  ngOnInit() {
    this.cargarRepartidores();
  }

  ionViewWillEnter() {
    this.cargarRepartidores();
  }

  nuevoFormulario(): RepartidorFormulario {
    return {
      cui: null,
      nombre: '',
      apellidos: '',
      licencia: '',
      telefono: ''
    };
  }

  cargarRepartidores() {
    this.cargando = true;
    this.mensaje = '';
    this.error = '';

    this.apiService.obtenerRepartidores().subscribe({
      next: (repartidores) => {
        this.repartidores = repartidores;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los repartidores. Verifica que el backend esté encendido.';
        this.cargando = false;
      }
    });
  }

  guardarRepartidor() {
    this.mensaje = '';
    this.error = '';

    if (
      !this.formulario.cui ||
      !this.formulario.nombre.trim() ||
      !this.formulario.apellidos.trim() ||
      !this.formulario.licencia.trim() ||
      !this.formulario.telefono.trim()
    ) {
      this.error = 'Debe completar todos los campos.';
      return;
    }

    const repartidor: Repartidor = {
      cui: Number(this.formulario.cui),
      nombre: this.formulario.nombre,
      apellidos: this.formulario.apellidos,
      licencia: this.formulario.licencia,
      telefono: this.formulario.telefono
    };

    if (this.editando) {
      this.apiService.modificarRepartidor(repartidor.cui, repartidor).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.cancelarEdicion();
          this.cargarRepartidores();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo modificar el repartidor.';
        }
      });
    } else {
      this.apiService.crearRepartidor(repartidor).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.formulario = this.nuevoFormulario();
          this.cargarRepartidores();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo crear el repartidor.';
        }
      });
    }
  }

  editarRepartidor(repartidor: Repartidor) {
    this.editando = true;
    this.mensaje = '';
    this.error = '';

    this.formulario = {
      cui: repartidor.cui,
      nombre: repartidor.nombre,
      apellidos: repartidor.apellidos,
      licencia: repartidor.licencia,
      telefono: repartidor.telefono
    };
  }

  cancelarEdicion() {
    this.editando = false;
    this.formulario = this.nuevoFormulario();
  }

  eliminarRepartidor(cui: number) {
    const confirmar = confirm('¿Está seguro de eliminar este repartidor?');

    if (!confirmar) {
      return;
    }

    this.apiService.eliminarRepartidor(cui).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargarRepartidores();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo eliminar el repartidor.';
      }
    });
  }

  cargarCsvRepartidores(event: Event) {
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

  this.apiService.cargarRepartidoresCsv(file).subscribe({
    next: (respuesta) => {
      this.mensaje = respuesta;
      this.cargandoCsv = false;
      this.cargarRepartidores();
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