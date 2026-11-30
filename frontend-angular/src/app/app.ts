import { Component } from '@angular/core';
import { Clientes } from './clientes/clientes';
import { Botijoes } from './botijoes/botijoes';
import { Pedidos } from './pedidos/pedidos';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Clientes, Botijoes, Pedidos],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  aba: 'clientes' | 'botijoes' | 'pedidos' = 'clientes';
}
