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

import {
  Cliente,
  ClienteFormulario,
  formularioClienteVazio,
} from '../models/cliente.model';
import { ClienteApiService } from '../services/cliente';

@Component({
  selector: 'app-clientes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './clientes.html',
  styleUrl: './clientes.css',
})
export class Clientes implements OnInit {
  // Comunicação com o Spring Boot.
  private readonly api = inject(ClienteApiService);

  // Identifica se o código está executando no navegador.
  private readonly plataforma = inject(PLATFORM_ID);

  // Solicita a atualização visual do componente.
  private readonly cdr = inject(ChangeDetectorRef);

  // Dados da tela.
  clientes: Cliente[] = [];
  formulario: ClienteFormulario = formularioClienteVazio();

  editandoId: number | null = null;
  exibindoFormulario = false;
  carregando = false;
  salvando = false;

  mensagem = '';
  erro = '';
  filtro = '';

  // Carrega os clientes quando o componente inicia.
  ngOnInit(): void {
    if (isPlatformBrowser(this.plataforma)) {
      this.listar();
    }
  }

  // Pesquisa por nome, telefone, endereço, bairro ou ID.
  get clientesFiltrados(): Cliente[] {
    const termo = this.filtro.trim().toLocaleLowerCase('pt-BR');

    if (!termo) {
      return this.clientes;
    }

    return this.clientes.filter((cliente) =>
      `${cliente.nomeCliente} ${cliente.telefone} ${cliente.endereco} ${cliente.bairro ?? ''} ${cliente.idCliente ?? ''}`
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
      next: (dados: Cliente[]) => {
        this.clientes = dados ?? [];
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

  // Prepara um novo cadastro.
  novo(): void {
    this.formulario = formularioClienteVazio();
    this.editandoId = null;
    this.exibindoFormulario = true;
    this.erro = '';
    this.mensagem = '';
    this.cdr.markForCheck();
  }

  // Prepara a edição de um cliente.
  editar(cliente: Cliente): void {
    if (cliente.idCliente == null) return;

    this.editandoId = cliente.idCliente;
    this.formulario = {
      nomeCliente: cliente.nomeCliente ?? '',
      telefone: cliente.telefone ?? '',
      endereco: cliente.endereco ?? '',
      bairro: cliente.bairro ?? '',
      ativo: cliente.ativo ?? true,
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
    this.formulario = formularioClienteVazio();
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
          ? 'Cliente cadastrado com sucesso.'
          : 'Cliente atualizado com sucesso.';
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

  // DELETE - Excluir cliente.
  excluir(cliente: Cliente): void {
    if (cliente.idCliente == null) return;

    if (!confirm(`Deseja realmente excluir ${cliente.nomeCliente}?`)) {
      return;
    }

    this.erro = '';
    this.mensagem = '';

    this.api.excluir(cliente.idCliente).subscribe({
      next: () => {
        this.mensagem = 'Cliente excluído com sucesso.';
        this.listar();
        this.cdr.markForCheck();
      },
      error: (falha: unknown) => {
        this.erro = this.descreverErro(falha);
        this.cdr.markForCheck();
      },
    });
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
      return 'Cliente não encontrado.';
    }

    return `Erro HTTP ${falha.status}. Consulte o terminal do Spring Boot.`;
  }
}
