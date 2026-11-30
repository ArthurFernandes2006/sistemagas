package com.fatecferraz.sistemagas.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade Pedido do estudo de caso (atividade 96).
 * Lombok substitui os getters/setters e construtores manuais.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPedido;

    @NotNull(message = "Informe o ID do cliente.")
    private Integer idCliente;

    @NotNull(message = "Informe o ID do botijão.")
    private Integer idBotijao;

    /** Quando omitido, PedidoService preenche com a data atual. */
    private LocalDate dataPedido;

    private boolean statusPedido;
}
