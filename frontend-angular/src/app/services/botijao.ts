import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Botijao, BotijaoFormulario } from '../models/botijao.model';

// Disponibiliza o Service para os componentes da aplicação.
@Injectable({ providedIn: 'root' })
export class BotijaoApiService {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/botijoes';

  // GET: listar todos.
  listar(): Observable<Botijao[]> {
    return this.http.get<Botijao[]>(this.url);
  }

  // GET: consultar pelo identificador.
  buscarPorId(id: number): Observable<Botijao> {
    return this.http.get<Botijao>(`${this.url}/${id}`);
  }

  // POST: cadastrar.
  cadastrar(botijao: BotijaoFormulario): Observable<Botijao> {
    return this.http.post<Botijao>(this.url, botijao);
  }

  // PUT: atualizar pelo identificador.
  atualizar(id: number, botijao: BotijaoFormulario): Observable<Botijao> {
    return this.http.put<Botijao>(`${this.url}/${id}`, botijao);
  }

  // DELETE: excluir pelo identificador.
  excluir(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
