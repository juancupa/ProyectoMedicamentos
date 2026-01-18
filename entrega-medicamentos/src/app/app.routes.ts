
import { Component } from '@angular/core';
import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { authGuard } from './core/guard/auth.guard';


export const routes: Routes = [

    { path: '', redirectTo: 'login', pathMatch: 'full' },
    { path:'login',component:LoginComponent},
    { path:'register',loadComponent:() => import('./features/auth/register/register.component')
      .then(m=>m.RegisterComponent)
    },

    {path:'solicitud',loadComponent:()=>import('./features/solicitudes/solicitudes.component')
          .then(m=>m.SolicitudesComponent),
          canActivate: [authGuard]
    },
    {path:'**',redirectTo:'login'}


];
