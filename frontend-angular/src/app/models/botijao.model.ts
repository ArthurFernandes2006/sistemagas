// Representa os dados que chegam da API Spring Boot (/api/botijoes).
export interface Botijao {
  idBotijao?: number;
  tipoBotijao: string;
  pesoBotijao: number;
  valorUnitario: number;
  quantidadeEstoque: number;
}

// O formulário não envia o identificador gerado pelo banco.
export type BotijaoFormulario = Omit<Botijao, 'idBotijao'>;

// Define valores iniciais quando abrimos um novo cadastro.
export function formularioBotijaoVazio(): BotijaoFormulario {
  return {
    tipoBotijao: '',
    pesoBotijao: 0,
    valorUnitario: 0,
    quantidadeEstoque: 0,
  };
}
