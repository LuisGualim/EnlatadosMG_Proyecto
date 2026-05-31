import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Vehiculo } from '../../services/api.service';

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
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

interface VehiculoFormulario {
  placa: string;
  marca: string;
  modelo: string;
  color: string;
  anio: number | null;
}

@Component({
  selector: 'app-vehiculos',
  templateUrl: './vehiculos.page.html',
  styleUrls: ['./vehiculos.page.scss'],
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
  ]
})
export class VehiculosPage implements OnInit {

  vehiculos: Vehiculo[] = [];

  formulario: VehiculoFormulario = this.nuevoFormulario();

  editando = false;
  cargando = false;
  cargandoCsv = false;
nombreArchivoCsv = '';
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  ngOnInit() {
    this.cargarVehiculos();
  }

  ionViewWillEnter() {
    this.cargarVehiculos();
  }

  nuevoFormulario(): VehiculoFormulario {
    return {
      placa: '',
      marca: '',
      modelo: '',
      color: '',
      anio: null
    };
  }

  cargarVehiculos() {
    this.cargando = true;
    this.mensaje = '';
    this.error = '';

    this.apiService.obtenerVehiculos().subscribe({
      next: (vehiculos) => {
        this.vehiculos = vehiculos;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los vehículos. Verifica que el backend esté encendido.';
        this.cargando = false;
      }
    });
  }

  guardarVehiculo() {
    this.mensaje = '';
    this.error = '';

    if (
      !this.formulario.placa.trim() ||
      !this.formulario.marca.trim() ||
      !this.formulario.modelo.trim() ||
      !this.formulario.color.trim() ||
      !this.formulario.anio
    ) {
      this.error = 'Debe completar todos los campos.';
      return;
    }

    const vehiculo: Vehiculo = {
      placa: this.formulario.placa.trim().toUpperCase(),
      marca: this.formulario.marca.trim(),
      modelo: this.formulario.modelo.trim(),
      color: this.formulario.color.trim(),
      anio: Number(this.formulario.anio)
    };

    if (this.editando) {
      this.apiService.modificarVehiculo(vehiculo.placa, vehiculo).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.cancelarEdicion();
          this.cargarVehiculos();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo modificar el vehículo.';
        }
      });
    } else {
      this.apiService.crearVehiculo(vehiculo).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.formulario = this.nuevoFormulario();
          this.cargarVehiculos();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo crear el vehículo.';
        }
      });
    }
  }

  editarVehiculo(vehiculo: Vehiculo) {
    this.editando = true;
    this.mensaje = '';
    this.error = '';

    this.formulario = {
      placa: vehiculo.placa,
      marca: vehiculo.marca,
      modelo: vehiculo.modelo,
      color: vehiculo.color,
      anio: vehiculo.anio
    };
  }

  cancelarEdicion() {
    this.editando = false;
    this.formulario = this.nuevoFormulario();
  }

  eliminarVehiculo(placa: string) {
    const confirmar = confirm('¿Está seguro de eliminar este vehículo?');

    if (!confirmar) {
      return;
    }

    this.apiService.eliminarVehiculo(placa).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargarVehiculos();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo eliminar el vehículo.';
      }
    });
  }
  cargarCsvVehiculos(event: Event) {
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

  this.apiService.cargarVehiculosCsv(file).subscribe({
    next: (respuesta) => {
      this.mensaje = respuesta;
      this.cargandoCsv = false;
      this.cargarVehiculos();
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