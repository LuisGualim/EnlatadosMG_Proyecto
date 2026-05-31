import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService } from '../../services/api.service';

import {
  IonButton,
  IonContent,
  IonInput,
  IonItem,
  IonSpinner,
  IonText
} from '@ionic/angular/standalone';

@Component({
  selector: 'app-login',
  templateUrl: './login.page.html',
  styleUrls: ['./login.page.scss'],
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,

    IonContent,
    IonItem,
    IonInput,
    IonButton,
    IonText,
    IonSpinner
  ]
})
export class LoginPage implements OnInit {

  id: number | null = null;
  password = '';

  cargando = false;
  error = '';

  constructor(
    private apiService: ApiService,
    private router: Router
  ) { }

  ngOnInit() {
    const usuario = localStorage.getItem('usuario');

    if (usuario) {
      this.router.navigate(['/home']);
    }
  }

  iniciarSesion() {
    this.error = '';

    if (!this.id || !this.password.trim()) {
      this.error = 'Debe ingresar ID y contraseña.';
      return;
    }

    this.cargando = true;

    this.apiService.login(Number(this.id), this.password).subscribe({
      next: (usuario) => {
        localStorage.setItem('usuario', JSON.stringify(usuario));
        this.cargando = false;
        this.router.navigate(['/home']);
      },
      error: () => {
        this.error = 'Credenciales incorrectas. Verifique su ID y contraseña.';
        this.cargando = false;
      }
    });
  }
}