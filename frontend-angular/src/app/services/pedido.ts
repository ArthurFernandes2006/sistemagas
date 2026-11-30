import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Pedido, PedidoFormulario } from '../models/pedido.model';

// Disponibiliza o Service para os componentes da aplicação.
@Injectable({ providedIn: 'root' })
export class PedidoApiService {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/pedidos';

  // GET: listar todos.
  listar(): Observable<Pedido[]> {
    return this.http.get<Pedido[]>(this.url);
  }

  // GET: consultar pelo identificador.
  buscarPorId(id: number): Observable<Pedido> {
    return this.http.get<Pedido>(`${this.url}/${id}`);
  }

  // POST: cadastrar.
  cadastrar(pedido: PedidoFormulario): Observable<Pedido> {
    return this.http.post<Pedido>(this.url, pedido);
  }

  // PUT: atualizar pelo identificador.
  atualizar(id: number, pedido: PedidoFormulario): Observable<Pedido> {
    return this.http.put<Pedido>(`${this.url}/${id}`, pedido);
  }

  // DELETE: excluir pelo identificador.
  excluir(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
