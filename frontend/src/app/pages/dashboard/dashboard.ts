import { Component, OnInit, signal } from '@angular/core';
import {
  MovieService,
  StudioWinCount,
  YearWinnerCount,
  ProducerInterval,
  Movie,
} from '../../services/movie.service';

@Component({
  imports: [],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard implements OnInit {
  anos = signal<YearWinnerCount[]>([]);
  estudios = signal<StudioWinCount[]>([]);
  maioresIntervalos = signal<ProducerInterval[]>([]);
  menoresIntervalos = signal<ProducerInterval[]>([]);
  vencedores = signal<Movie[]>([]);

  constructor(private movieService: MovieService) {}

  ngOnInit(): void {
    this.movieService
      .buscarAnosComMaisDeUmVencedor()
      .subscribe((resposta) => this.anos.set(resposta.years));
    this.movieService
      .buscarEstudiosComMaisVitorias()
      .subscribe((resposta) => this.estudios.set(resposta.studios.slice(0, 3)));
    this.movieService.buscarIntervalosDosProdutores().subscribe((resposta) => {
      this.maioresIntervalos.set(resposta.max);
      this.menoresIntervalos.set(resposta.min);
    });
  }
  
  buscarVencedores(ano: string): void {
    if (!ano) {
      return;
    }
    this.movieService
      .buscarVencedoresPorAno(ano)
      .subscribe((resposta) => this.vencedores.set(resposta));
  }
}
