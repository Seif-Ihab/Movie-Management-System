import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms'; 
import { MovieService } from '../../../core/services/movie.service';

@Component({
  selector: 'app-get-movies',
  imports: [FormsModule, CommonModule],
  templateUrl: './get-movies.html',
  styleUrl: './get-movies.css',
})
export class GetMovies {
  private movieService = inject(MovieService);
  
 importMode: 'imdb' | 'title' = 'imdb';
  inputText: string = '';
  previewList: any[] = []; 
  isLoading: boolean = false;

 
  processInput() {
    this.previewList = [];
    if (!this.inputText.trim()) return;

    if (this.importMode === 'imdb') {
      const ids = this.inputText.split(',')
        .map(id => id.trim())
        .filter(id => id.startsWith('tt')); 
      
      this.previewList = ids.map(id => ({ imdbId: id, title: 'Pending Import...', year: '-' }));
    } else {
      // Parsing: Name(Year)
      const entries = this.inputText.split(',')
        .map(item => {
          const match = item.match(/(.*)\((.*)\)/);
          return {
            title: match ? match[1].trim() : item.trim(),
            year: match ? match[2].trim() : 'N/A'
          };
        })
        .filter(m => m.title !== '');
      
      this.previewList = entries;
    }
  }

  
  confirmImport() {
    if (this.previewList.length === 0) return;
    this.isLoading = true;

    if (this.importMode === 'imdb') {
      const ids = this.previewList.map(m => m.imdbId);
      this.movieService.adminImportByIds(ids).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      const movies = this.previewList.map(m => ({ title: m.title, year: m.year }));
      this.movieService.adminImportByTitles(movies).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess() {
    this.isLoading = false;
    alert('Movies imported successfully to Database!');
    this.previewList = [];
    this.inputText = '';
  }

  private handleError(err: any) {
    this.isLoading = false;
    console.error(err);
    alert('Import failed. Check console for details.');
  }
}
