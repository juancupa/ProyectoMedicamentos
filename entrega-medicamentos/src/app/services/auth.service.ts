import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root'})
export class AuthService {

  private url= 'http://localhost:9494/auth';

  constructor(private http:HttpClient) { }


  register(data:any):Observable<any>{
    return this.http.post(`${this.url}/register`,data);
  }

    login(data:any):Observable<any>{
      return this.http.post(`${this.url}/login`,data);
    }



}
