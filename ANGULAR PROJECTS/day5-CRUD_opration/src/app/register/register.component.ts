import { Component } from '@angular/core';
import { customer } from '../customer';
import { FormsModule } from '@angular/forms';
import { CustService } from '../cust.service';

@Component({
  selector: 'app-register',
  imports: [FormsModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  
  constructor(private cs : CustService){

  }

  c1=new customer();
  
  public register(cc:customer){
    this.cs.registercust(cc).subscribe();
  }
}
