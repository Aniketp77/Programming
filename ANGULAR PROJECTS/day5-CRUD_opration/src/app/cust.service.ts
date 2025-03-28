import { Injectable } from '@angular/core';
import { customer } from './customer';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class CustService {

  constructor(private ht : HttpClient) { }

  public registercust(cc:customer){
    let url="http://localhost:8080/customer/savecustomer";
    return this.ht.post(url,cc);
  }
}
