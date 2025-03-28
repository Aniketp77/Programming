import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,CommonModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'day4-conditions';
  
  myvar=false;
  age=19;
  
  number=2;
  
  color='pink';
  
  choice= 10;

  arr=[2,3,4,5,6];

  studentobj=[
    {
      id:1,
      name:'aniket',
      age:26
    },
    {
      id:2,
      name:'vishal',
      age:23
    },
    {
      id:3,
      name:'rahul',
      age:22
    }
  ]


}

