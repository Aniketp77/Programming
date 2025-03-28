import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { StudentModule } from './student/student.module';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,StudentModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'day2-model';
}
