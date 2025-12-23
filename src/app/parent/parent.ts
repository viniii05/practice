import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Fakeapiservice } from '../fakeapiservice';
import { Child } from '../child/child';

@Component({
  selector: 'app-parent',
    standalone: true,
  imports: [CommonModule, Child],
  templateUrl: './parent.html',
  styleUrls: ['./parent.css'],
})
export class Parent {
  brand: string = '';
  description: string = '';
  id: any;

  constructor(private fakeapiservice: Fakeapiservice) {}

  updateDescription() {
    const product = this.fakeapiservice.getProductByIdName(this.id);
    // this.description = product ? product.description : 'Product not found';
  }

  parentItems: string[] = [];
  onChildEvent(item: string) {
    this.parentItems.push(item);
  }
}
