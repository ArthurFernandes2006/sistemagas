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
  Botijao,
  BotijaoFormulario,
  formularioBotijaoVazio,
} from '../models/botijao.model';
import { BotijaoApiService } from '../services/botijao';

@Component({
  selector: 'app-botijoes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './botijoes.html',
  styleUrl: './botijoes.css',
})
export class Botijoes implements OnInit {
  // Comunicação com o Spring Boot.
  private readonly api = inject(BotijaoApiService);

  // Identifica se o código está executando no navegador.
  private readonly plataforma = inject(PLATFORM_ID);

  // Solicita a atualização visual do componente.
  private readonly cdr = inject(ChangeDetectorRef);

  // Dados da tela.
  botijoes: Botijao[] = [];
  formulario: BotijaoFormulario = formularioBotijaoVazio();

  editandoId: number | null = null;
  exibindoFormulario = false;
  carregando = false;
  salvando = false;

  mensagem = '';
  erro = '';
  filtro = '';

  // Carrega os botijões quando o componente inicia.
  ngOnInit(): void {
    if (isPlatformBrowser(this.plataforma)) {
      this.listar();
    }
  }

  // Pesquisa por tipo ou ID.
  get botijoesFiltrados(): Botijao[] {
    const termo = this.filtro.trim().toLocaleLowerCase('pt-BR');

    if (!termo) {
      return this.botijoes;
    }

    return this.botijoes.filter((botijao) =>
      `${botijao.tipoBotijao} ${botijao.idBotijao ?? ''}`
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
      next: (dados: Botijao[]) => {
        this.botijoes = dados ?? [];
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
    this.formulario = formularioBotijaoVazio();
    this.editandoId = null;
    this.exibindoFormulario = true;
    this.erro = '';
    this.mensagem = '';
    this.cdr.markForCheck();
  }

  // Prepara a edição de um botijão.
  editar(botijao: Botijao): void {
    if (botijao.idBotijao == null) return;

    this.editandoId = botijao.idBotijao;
    this.formulario = {
      tipoBotijao: botijao.tipoBotijao ?? '',
      pesoBotijao: botijao.pesoBotijao ?? 0,
      valorUnitario: botijao.valorUnitario ?? 0,
      quantidadeEstoque: botijao.quantidadeEstoque ?? 0,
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
    this.formulario = formularioBotijaoVazio();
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
          ? 'Botijão cadastrado com sucesso.'
          : 'Botijão atualizado com sucesso.';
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

  // DELETE - Excluir botijão.
  excluir(botijao: Botijao): void {
    if (botijao.idBotijao == null) return;

    if (!confirm(`Deseja realmente excluir o botijão ${botijao.tipoBotijao}?`)) {
      return;
    }

    this.erro = '';
    this.mensagem = '';

    this.api.excluir(botijao.idBotijao).subscribe({
      next: () => {
        this.mensagem = 'Botijão excluído com sucesso.';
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
      return 'Botijão não encontrado.';
    }

    return `Erro HTTP ${falha.status}. Consulte o terminal do Spring Boot.`;
  }
}
