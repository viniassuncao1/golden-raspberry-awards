import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface YearWinnerCount {
  year: number;
  winnerCount: number;
}

export interface StudioWinCount {
  name: string;
  winCount: number;
}

export interface ProducerInterval {
  producer: string;
  interval: number;
  previousWin: number;
  followingWin: number;
}

export interface Movie {
  id: number;
  year: number;
  title: string;
  winner: boolean;
}

@Injectable({ providedIn: 'root' })
export class MovieService {
  private url = 'https://challenge.outsera.tech/api/movies';

  constructor(private http: HttpClient) {}

  buscarAnosComMaisDeUmVencedor(): Observable<{ years: YearWinnerCount[] }> {
    return this.http.get<{ years: YearWinnerCount[] }>(`${this.url}/yearsWithMultipleWinners`);
  }

  buscarEstudiosComMaisVitorias(): Observable<{ studios: StudioWinCount[] }> {
    return this.http.get<{ studios: StudioWinCount[] }>(`${this.url}/studiosWithWinCount`);
  }

  buscarIntervalosDosProdutores(): Observable<{
    min: ProducerInterval[];
    max: ProducerInterval[];
  }> {
    return this.http.get<{ min: ProducerInterval[]; max: ProducerInterval[] }>(
      `${this.url}/maxMinWinIntervalForProducers`,
    );
  }

  buscarVencedoresPorAno(ano: string): Observable<Movie[]> {
    return this.http.get<Movie[]>(`${this.url}/winnersByYear?year=${ano}`);
  }

  buscarFilmes(
    pagina: number,
    ano: string,
    vencedor: string,
  ): Observable<{ content: Movie[]; totalPages: number }> {
    let endereco = `${this.url}?page=${pagina}&size=10`;
    if (ano) {
      endereco += `&year=${ano}`;
    }
    if (vencedor) {
      endereco += `&winner=${vencedor}`;
    }
    return this.http.get<{ content: Movie[]; totalPages: number }>(endereco);
  }
}
