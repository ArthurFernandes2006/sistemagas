package com.fatecferraz.sistemagas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade Botijão do estudo de caso (atividade 96).
 * Lombok substitui os getters/setters e construtores manuais.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BotijaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idBotijao;

    @NotBlank(message = "Informe o tipo do botijão.")
    @Size(max = 80, message = "O tipo deve ter no máximo 80 caracteres.")
    private String tipoBotijao;

    @Positive(message = "Informe um peso válido para o botijão.")
    private double pesoBotijao;

    @Positive(message = "Informe um valor unitário válido.")
    private double valorUnitario;

    @Min(value = 0, message = "A quantidade em estoque não pode ser negativa.")
    private int quantidadeEstoque;
}
