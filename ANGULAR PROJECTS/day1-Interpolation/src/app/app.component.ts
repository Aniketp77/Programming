import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'day1Interpolation';

  name="aniket paradeshi"

  a=10;
  b=20;

  display(){
    return "i love  bharat"
  }
    arr=[10,30,54,45,];

    obj={

      name:'aniket',
      age:20
    }
}
