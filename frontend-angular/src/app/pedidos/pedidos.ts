import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import {
  ChangeDetectorRef,
  Component,
  OnInit,
  PLATFORM_ID,
  inject,
} from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';

import { Cliente } from '../models/cliente.model';
import { Botijao } from '../models/botijao.model';
import {
  Pedido,
  PedidoFormulario,
  formularioPedidoVazio,
} from '../models/pedido.model';
import { ClienteApiService } from '../services/cliente';
import { BotijaoApiService } from '../services/botijao';
import { PedidoApiService } from '../services/pedido';

@Component({
  selector: 'app-pedidos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './pedidos.html',
  styleUrl: './pedidos.css',
})
export class Pedidos implements OnInit {
  // Comunicação com o Spring Boot.
  private readonly api = inject(PedidoApiService);
  private readonly clientesApi = inject(ClienteApiService);
  private readonly botijoesApi = inject(BotijaoApiService);

  // Identifica se o código está executando no navegador.
  private readonly plataforma = inject(PLATFORM_ID);

  // Solicita a atualização visual do componente.
  private readonly cdr = inject(ChangeDetectorRef);

  // Dados da tela.
  pedidos: Pedido[] = [];
  clientes: Cliente[] = [];
  botijoes: Botijao[] = [];
  formulario: PedidoFormulario = formularioPedidoVazio();

  editandoId: number | null = null;
  exibindoFormulario = false;
  carregando = false;
  salvando = false;

  mensagem = '';
  erro = '';
  filtro = '';

  // Carrega pedidos e as listas usadas no formulário.
  ngOnInit(): void {
    if (isPlatformBrowser(this.plataforma)) {
      this.listar();
      this.carregarListas();
    }
  }

  // Pesquisa por ID do pedido, cliente, botijão ou data.
  get pedidosFiltrados(): Pedido[] {
    const termo = this.filtro.trim().toLocaleLowerCase('pt-BR');

    if (!termo) {
      return this.pedidos;
    }

    return this.pedidos.filter((pedido) =>
      `${pedido.idPedido ?? ''} ${pedido.idCliente} ${pedido.idBotijao} ${pedido.dataPedido ?? ''}`
        .toLocaleLowerCase('pt-BR')
        .includes(termo),
    );
  }

  // GET - Consultar todos.
  listar(): void {
    this.carregando = true;
    this.erro = '';
    this.cdr.markForCheck();

    this.api.listar().subscribe({
      next: (dados: Pedido[]) => {
        this.pedidos = dados ?? [];
        this.carregando = false;
        this.cdr.markForCheck();
      },
      error: (falha: unknown) => {
        this.carregando = false;
        this.erro = this.descreverErro(falha);
        this.cdr.markForCheck();
      },
    });
  }

  // GET - Clientes e botijões para os campos de seleção.
  carregarListas(): void {
    this.clientesApi.listar().subscribe({
      next: (dados: Cliente[]) => {
        this.clientes = dados ?? [];
        this.cdr.markForCheck();
      },
      error: () => {
        this.erro = 'Não foi possível carregar a lista de clientes.';
        this.cdr.markForCheck();
      },
    });

    this.botijoesApi.listar().subscribe({
      next: (dados: Botijao[]) => {
        this.botijoes = dados ?? [];
        this.cdr.markForCheck();
      },
      error: () => {
        this.erro = 'Não foi possível carregar a lista de botijões.';
        this.cdr.markForCheck();
      },
    });
  }

  // Prepara um novo cadastro.
  novo(): void {
    this.formulario = formularioPedidoVazio();
    this.editandoId = null;
    this.exibindoFormulario = true;
    this.erro = '';
    this.mensagem = '';
    this.cdr.markForCheck();
  }

  // Prepara a edição de um pedido.
  editar(pedido: Pedido): void {
    if (pedido.idPedido == null) return;

    this.editandoId = pedido.idPedido;
    this.formulario = {
      idCliente: pedido.idCliente ?? 0,
      idBotijao: pedido.idBotijao ?? 0,
      dataPedido: pedido.dataPedido?.slice(0, 10) ?? '',
      statusPedido: pedido.statusPedido ?? false,
    };

    this.exibindoFormulario = true;
    this.erro = '';
    this.mensagem = '';
    this.cdr.markForCheck();
  }

  // Fecha o formulário.
  cancelar(): void {
    this.exibindoFormulario = false;
    this.editandoId = null;
    this.formulario = formularioPedidoVazio();
    this.erro = '';
    this.cdr.markForCheck();
  }

  // POST - Cadastrar / PUT - Atualizar.
  salvar(form: NgForm): void {
    if (form.invalid || this.salvando) {
      form.control.markAllAsTouched();
      return;
    }

    this.salvando = true;
    this.erro = '';

    const criando = this.editandoId === null;

    const operacao = criando
      ? this.api.cadastrar(this.formulario)
      : this.api.atualizar(this.editandoId!, this.formulario);

    operacao.subscribe({
      next: () => {
        this.salvando = false;
        this.cancelar();
        this.mensagem = criando
          ? 'Pedido cadastrado com sucesso.'
          : 'Pedido atualizado com sucesso.';
        this.listar();
        this.cdr.markForCheck();
      },
      error: (falha: unknown) => {
        this.salvando = false;
        this.erro = this.descreverErro(falha);
        this.cdr.markForCheck();
      },
    });
  }

  // DELETE - Excluir pedido.
  excluir(pedido: Pedido): void {
    if (pedido.idPedido == null) return;

    if (!confirm(`Deseja realmente excluir o pedido #${pedido.idPedido}?`)) {
      return;
    }

    this.erro = '';
    this.mensagem = '';

    this.api.excluir(pedido.idPedido).subscribe({
      next: () => {
        this.mensagem = 'Pedido excluído com sucesso.';
        this.listar();
        this.cdr.markForCheck();
      },
      error: (falha: unknown) => {
        this.erro = this.descreverErro(falha);
        this.cdr.markForCheck();
      },
    });
  }

  // Exibe o nome do cliente na tabela.
  nomeCliente(id: number): string {
    return this.clientes.find((cliente) => cliente.idCliente === id)?.nomeCliente ?? `#${id}`;
  }

  // Exibe o tipo do botijão na tabela.
  tipoBotijao(id: number): string {
    return this.botijoes.find((botijao) => botijao.idBotijao === id)?.tipoBotijao ?? `#${id}`;
  }

  // Traduz os erros HTTP em mensagens.
  private descreverErro(falha: unknown): string {
    if (!(falha instanceof HttpErrorResponse)) {
      return 'Ocorreu um erro inesperado.';
    }

    if (falha.status === 0) {
      return 'Não foi possível acessar a API Spring Boot.';
    }

    if (falha.status === 400) {
      return 'Dados inválidos. Confira o formulário.';
    }

    if (falha.status === 404) {
      return 'Pedido não encontrado.';
    }

    return `Erro HTTP ${falha.status}. Consulte o terminal do Spring Boot.`;
  }
}
