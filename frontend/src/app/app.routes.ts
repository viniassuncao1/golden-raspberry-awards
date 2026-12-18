import { Routes } from '@angular/router';
import { MovieList } from './pages/movie-list/movie-list';
import { Dashboard } from './pages/dashboard/dashboard';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: Dashboard },
  { path: 'list', component: MovieList },
  { path: '**', redirectTo: 'dashboard' },
];