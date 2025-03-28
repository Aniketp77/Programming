import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'functions';

display(a){
  alert("welcome to india");
  console.log(a)
}

add(a,b){
 var c=Number(a)+Number(b)
  alert(c);
}

name="aniket";
}
