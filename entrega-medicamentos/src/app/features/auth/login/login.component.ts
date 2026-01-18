import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../services/auth.service';
import { Router, RouterLink } from '@angular/router';
import { raceWith } from 'rxjs';
import { CommonModule, NgIf } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule, NgIf,RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})
export class LoginComponent {


  constructor(
      private fb:FormBuilder,
      private authService:AuthService,
      private router:Router
  ){}

  form=this.fb.group({
    username:['',Validators.required],
    password:['',Validators.required]
  });

    submit(){
      if(this.form.invalid)return;

      console.log(this.form.value)
      this.authService.login(this.form.value).subscribe({
        next:(res: any)=>{
            console.log('Login OK',res);
            localStorage.setItem('token',res.token)
            this.router.navigate(['/solicitud']);
        },
        error:(err)=>{
          console.error(err);
        }
      });
    }


}
