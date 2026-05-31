import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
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
  IonItem,
  IonLabel,
  IonTitle,
  IonToolbar
} from '@ionic/angular/standalone';

@Component({
  selector: 'app-perfil',
  templateUrl: './perfil.page.html',
  styleUrls: ['./perfil.page.scss'],
  standalone: true,
  imports: [
    CommonModule,

    IonHeader,
    IonToolbar,
    IonTitle,
    IonContent,
    IonButtons,
    IonBackButton,
    IonCard,
    IonCardHeader,
    IonCardTitle,
    IonCardContent,
    IonButton
  ]
})
export class PerfilPage implements OnInit {

  usuario: Usuario | null = null;
  cargando = false;
  error = '';

  constructor(
    private apiService: ApiService,
    private router: Router
  ) { }

  ngOnInit() {
    this.cargarPerfil();
  }

  ionViewWillEnter() {
    this.cargarPerfil();
  }

  cargarPerfil() {
    this.error = '';
    this.cargando = true;

    const usuarioGuardado = localStorage.getItem('usuario');

    if (!usuarioGuardado) {
      this.cargando = false;
      this.router.navigate(['/login']);
      return;
    }

    const usuarioLocal: Usuario = JSON.parse(usuarioGuardado);

    this.apiService.verPerfil(usuarioLocal.id).subscribe({
      next: (usuario) => {
        this.usuario = usuario;
        localStorage.setItem('usuario', JSON.stringify(usuario));
        this.cargando = false;
      },
      error: () => {
        this.error = 'No se pudo cargar el perfil del usuario.';
        this.usuario = usuarioLocal;
        this.cargando = false;
      }
    });
  }

  cerrarSesion() {
    localStorage.removeItem('usuario');
    this.router.navigate(['/login']);
  }
}