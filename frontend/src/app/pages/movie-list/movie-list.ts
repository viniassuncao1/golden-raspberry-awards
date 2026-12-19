import { Component, OnInit, signal } from '@angular/core';
import { Movie, MovieService } from '../../services/movie.service';

@Component({
  imports: [],
  selector: 'app-movie-list',
  styleUrl: './movie-list.css',
  templateUrl: './movie-list.html',
})
export class MovieList implements OnInit {
  filmes = signal<Movie[]>([]);
  pagina = signal(0);
  totalPaginas = signal(0);
  ano = '';
  vencedor = '';

  constructor(private movieService: MovieService) {}

  ngOnInit(): void {
    this.carregarFilmes();
  }

  carregarFilmes(): void {
    this.movieService.buscarFilmes(this.pagina(), this.ano, this.vencedor).subscribe((resposta) => {
      this.filmes.set(resposta.content);
      this.totalPaginas.set(resposta.totalPages);
    });
  }

  irParaPagina(numero: number): void {
    this.pagina.set(numero);
    this.carregarFilmes();
  }

  filtrar(ano: string, vencedor: string): void {
    this.ano = ano;
    this.vencedor = vencedor;
    this.irParaPagina(0);
  }
}
