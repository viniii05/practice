import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Products } from '../Products';

@Injectable({
  providedIn: 'root',
})
export class Fakeapiservice {
  constructor(private http:HttpClient) { }



 
  getAllPhotos(): Observable<Products[]>{
    return this.http.get<Products[]>("https://fakestoreapi.com/products");
  }

  getProductByIdName(id: number): Observable<Products> {
    return this.http.get<Products>(`https://fakestoreapi.com/products/${id}`);
  }
}
