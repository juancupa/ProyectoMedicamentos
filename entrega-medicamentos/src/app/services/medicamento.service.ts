import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MedicamentoService {

    private url = 'http://localhost:9494/api/medicamento';

  constructor(private http:HttpClient) { }

  getMedicamento():Observable<any[]>{
      return this.http.get<any[]>(this.url);
  }
}
