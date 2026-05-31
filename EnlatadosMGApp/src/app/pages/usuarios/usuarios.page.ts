import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Usuario } from '../../models/usuario';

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

interface UsuarioFormulario {
  id: number | null;
  nombre: string;
  apellidos: string;
  password: string;
}

@Component({
  selector: 'app-usuarios',
  templateUrl: './usuarios.page.html',
  styleUrls: ['./usuarios.page.scss'],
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
export class UsuariosPage implements OnInit {

  usuarios: Usuario[] = [];

  formulario: UsuarioFormulario = this.nuevoFormulario();

  editando = false;
  cargando = false;
  cargandoCsv = false;
  nombreArchivoCsv = '';
  mensaje = '';
  error = '';

  constructor(private apiService: ApiService) { }

  ngOnInit() {
    this.cargarUsuarios();
  }

  ionViewWillEnter() {
    this.cargarUsuarios();
  }

  nuevoFormulario(): UsuarioFormulario {
    return {
      id: null,
      nombre: '',
      apellidos: '',
      password: ''
    };
  }

  cargarUsuarios() {
    this.cargando = true;
    this.mensaje = '';
    this.error = '';

    this.apiService.obtenerUsuarios().subscribe({
      next: (usuarios) => {
        this.usuarios = usuarios;
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudieron cargar los usuarios.';
        this.cargando = false;
      }
    });
  }

  guardarUsuario() {
    this.mensaje = '';
    this.error = '';

    if (
      !this.formulario.id ||
      !this.formulario.nombre.trim() ||
      !this.formulario.apellidos.trim() ||
      !this.formulario.password.trim()
    ) {
      this.error = 'Debe completar todos los campos.';
      return;
    }

    const usuario: Usuario = {
      id: Number(this.formulario.id),
      nombre: this.formulario.nombre.trim(),
      apellidos: this.formulario.apellidos.trim(),
      password: this.formulario.password.trim()
    };

    if (this.editando) {
      this.apiService.modificarUsuario(usuario.id, usuario).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.cancelarEdicion();
          this.cargarUsuarios();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo modificar el usuario.';
        }
      });
    } else {
      this.apiService.crearUsuario(usuario).subscribe({
        next: (respuesta) => {
          this.mensaje = respuesta;
          this.formulario = this.nuevoFormulario();
          this.cargarUsuarios();
        },
        error: (err) => {
          this.error = err.error || 'No se pudo crear el usuario.';
        }
      });
    }
  }

  editarUsuario(usuario: Usuario) {
    this.editando = true;
    this.mensaje = '';
    this.error = '';

    this.formulario = {
      id: usuario.id,
      nombre: usuario.nombre,
      apellidos: usuario.apellidos,
      password: usuario.password
    };
  }

  cancelarEdicion() {
    this.editando = false;
    this.formulario = this.nuevoFormulario();
  }

  eliminarUsuario(id: number) {
    const confirmar = confirm('¿Está seguro de eliminar este usuario?');

    if (!confirmar) {
      return;
    }

    this.apiService.eliminarUsuario(id).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargarUsuarios();
      },
      error: (err) => {
        this.error = err.error || 'No se pudo eliminar el usuario.';
      }
    });
  }

  cargarCsvUsuarios(event: Event) {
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

    this.apiService.cargarUsuariosCsv(file).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta;
        this.cargandoCsv = false;
        this.cargarUsuarios();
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