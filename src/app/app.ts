import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Child } from "./child/child";
import { Parent } from "./parent/parent";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Parent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('project-Angular2');
}
