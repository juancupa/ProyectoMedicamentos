import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SolicitudService {

private url = 'http://localhost:9494/api/solicitud';

  constructor(private http:HttpClient) { }

  crearSolicitud(dto:any){
    return this.http.post(this.url,dto);
  }
}
