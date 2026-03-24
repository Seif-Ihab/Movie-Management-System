import { Component, input, output } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-pagination-button',
  imports: [CommonModule],
  templateUrl: './pagination-button.html',
  styleUrl: './pagination-button.css',
})
export class PaginationButton {
  currentPage = input.required<number>();
  totalPages = input.required<number>();

  pageChange = output<number>();

  onNext() {
    if (this.currentPage() < this.totalPages() - 1) {
      this.pageChange.emit(this.currentPage() + 1);
    }
  }

  onPrev() {
    if (this.currentPage() > 0) {
      this.pageChange.emit(this.currentPage() - 1);
    }
  }
}
