// Representa os dados que chegam da API Spring Boot (/api/clientes).
export interface Cliente {
  idCliente?: number;
  nomeCliente: string;
  telefone: string;
  endereco: string;
  bairro?: string;
  ativo: boolean;
}

// O formulário não envia o identificador gerado pelo banco.
export type ClienteFormulario = Omit<Cliente, 'idCliente'>;

// Define valores iniciais quando abrimos um novo cadastro.
export function formularioClienteVazio(): ClienteFormulario {
  return {
    nomeCliente: '',
    telefone: '',
    endereco: '',
    bairro: '',
    ativo: true,
  };
}
