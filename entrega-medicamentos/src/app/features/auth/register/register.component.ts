import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../services/auth.service';
import { NgIf } from '@angular/common';
import { Router } from '@angular/router';
@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule, NgIf],
  templateUrl: './register.component.html',
  styleUrl: './register.component.scss'
})
export class RegisterComponent {

    constructor(private fb: FormBuilder,private authService:AuthService,private router:Router){}

    form = this.fb.group({
        username:['',[Validators.required,Validators.minLength(3)]],
        email:['',[Validators.required,Validators.email]],
        password:['',[Validators.required,Validators.minLength(6)]]
    });

   submit(){
  if(this.form.invalid) return;

  this.authService.register(this.form.value).subscribe({
    next: res => {
      console.log('Registro OK', res);
      // mensaje opcional
      alert('Registro exitoso, ahora inicia sesión');
      // redirección al login
      this.router.navigate(['/login']);
    },
    error: err => console.error(err)
  });
}

}
