import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'index' },
  {
    path: 'index',
    loadComponent: () => import('./pages/landing/landing').then(m => m.Landing),
  },
  {
    path: 'user',
    loadComponent: () => import('./portals/user/user-home/user-home').then(m => m.UserHome),
  },
  {
    path: 'operator',
    loadComponent: () =>
      import('./portals/operator/operator-home/operator-home').then(m => m.OperatorHome),
  },
];