import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-child',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './child.html',
  styleUrl: './child.css',
})
export class Child {
  id: any;
  sendToParent() {
    console.log('Sending ID to parent:', this.id);
  }

  childItem: string="";

  @Output()
  childEvent = new EventEmitter<string>();

  addChildItem() {
    if(this.childItem.trim()) {
      this.childEvent.emit(this.childItem);
      this.childItem = "";
    }
  }
}
