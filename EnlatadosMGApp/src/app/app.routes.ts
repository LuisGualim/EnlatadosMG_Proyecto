import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full',
  },
  {
    path: 'login',
    loadComponent: () =>
      import('./pages/login/login.page').then((m) => m.LoginPage),
  },
  {
    path: 'home',
    loadComponent: () =>
      import('./pages/home/home.page').then((m) => m.HomePage),
    canActivate: [authGuard],
  },
  {
  path: 'usuarios',
  loadComponent: () =>
    import('./pages/usuarios/usuarios.page').then((m) => m.UsuariosPage),
  canActivate: [authGuard],
},
  {
    path: 'perfil',
    loadComponent: () =>
      import('./pages/perfil/perfil.page').then((m) => m.PerfilPage),
    canActivate: [authGuard],
  },
  {
    path: 'clientes',
    loadComponent: () =>
      import('./pages/clientes/clientes.page').then((m) => m.ClientesPage),
    canActivate: [authGuard],
  },
  {
    path: 'repartidores',
    loadComponent: () =>
      import('./pages/repartidores/repartidores.page').then((m) => m.RepartidoresPage),
    canActivate: [authGuard],
  },
  {
    path: 'vehiculos',
    loadComponent: () =>
      import('./pages/vehiculos/vehiculos.page').then((m) => m.VehiculosPage),
    canActivate: [authGuard],
  },
  {
    path: 'pedidos',
    loadComponent: () =>
      import('./pages/pedidos/pedidos.page').then((m) => m.PedidosPage),
    canActivate: [authGuard],
  },
  {
    path: 'reportes',
    loadComponent: () =>
      import('./pages/reportes/reportes.page').then((m) => m.ReportesPage),
    canActivate: [authGuard],
  },

  
];