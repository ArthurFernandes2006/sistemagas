// Representa os dados que chegam da API Spring Boot (/api/pedidos).
export interface Pedido {
  idPedido?: number;
  idCliente: number;
  idBotijao: number;
  dataPedido: string;
  statusPedido: boolean;
}

// O formulário não envia o identificador gerado pelo banco.
export type PedidoFormulario = Omit<Pedido, 'idPedido'>;

// Define valores iniciais quando abrimos um novo cadastro.
export function formularioPedidoVazio(): PedidoFormulario {
  return {
    idCliente: 0,
    idBotijao: 0,
    dataPedido: '',
    statusPedido: false,
  };
}
