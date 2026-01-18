import { Component, OnInit } from '@angular/core';
import { MedicamentoService } from '../../services/medicamento.service';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators,  } from '@angular/forms';
import { SolicitudService } from '../../services/solicitud.service';
import { CommonModule, NgIf } from '@angular/common';

interface Medicamento {
  id: number;
  nombre: string;
  isNoPos: boolean;
}

@Component({
  selector: 'app-solicitudes',
  standalone: true,
  imports: [ CommonModule,ReactiveFormsModule],
  templateUrl: './solicitudes.component.html',
  styleUrls: ['./solicitudes.component.scss']
})
export class SolicitudesComponent implements OnInit{


 ngOnInit(): void {

    this.formSolicitud = this.fb.group({
      idUser: [this.getUserIdFromToken()],
      idMedicamento: [null, Validators.required],
      numeroOrden: [{ value: '', disabled: true }, Validators.required],
      email: [{ value: '', disabled: true }, [Validators.required, Validators.email]],
      telefono: [{ value: '', disabled: true }, Validators.required],
      direccion: [{ value: '', disabled: true }, Validators.required],
    });

     this.medicamentosService.getMedicamento().subscribe(res => this.medicamentos = res);
    this.formSolicitud.get('idMedicamento')?.valueChanges.subscribe(id =>{
      if(id==null) return
      this.onMedicamentoChange(id);
    });
  }

  formSolicitud!: FormGroup;
  medicamentos: any[] = [];




  constructor(private medicamentosService:MedicamentoService,
              private fb:FormBuilder,
              private solicitudService:SolicitudService
  ){}

  getUserIdFromToken(): number | null {
    const token = localStorage.getItem('token');
    if (!token) return null;
    const payload = JSON.parse(atob(token.split('.')[1]));
    return payload?.id || null; // Ajusta según tu token
  }

    onMedicamentoChange(id: number) {
    const med = this.medicamentos.find(m => m.id == id);
    if (!med) return;

    const campos = ['numeroOrden','email','telefono','direccion'];

    if (med.noPos) {
      campos.forEach(field => {
        const control = this.formSolicitud.get(field);
        control?.enable();
        control?.setValidators(field === 'email' ? [Validators.required, Validators.email] : [Validators.required]);
        control?.updateValueAndValidity();
      });
    } else {
      campos.forEach(field => {
        const control = this.formSolicitud.get(field);
        control?.reset();
        control?.disable();
        control?.clearValidators();
        control?.updateValueAndValidity();
      });
    }
  }
  submit() {
    console.log(this.formSolicitud.value)
    if (this.formSolicitud.invalid) {
      this.formSolicitud.markAllAsTouched();
      return;
    }

    this.solicitudService.crearSolicitud(this.formSolicitud.value).subscribe({
      next: res => {
        alert('Solicitud enviada correctamente!');
        this.formSolicitud.reset({idUser: this.getUserIdFromToken()});
      },
      error: err => {
        console.error('Error al enviar solicitud', err);
        alert('Ocurrió un error al enviar la solicitud');
      }
    });


}

// Dentro de la clase SolicitudesComponent
isInvalid(controlName: string): boolean {
  const control = this.formSolicitud.get(controlName);
  return !!(control && control.invalid && (control.dirty || control.touched));
}



}
