package com.fatecferraz.sistemagas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade Cliente do estudo de caso (atividade 96).
 * Lombok substitui os getters/setters e construtores manuais.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCliente;

    @NotBlank(message = "Informe o nome do cliente.")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres.")
    private String nomeCliente;

    @NotBlank(message = "Informe o telefone do cliente.")
    @Size(max = 30, message = "O telefone deve ter no máximo 30 caracteres.")
    private String telefone;

    @NotBlank(message = "Informe o endereço do cliente.")
    @Size(max = 200, message = "O endereço deve ter no máximo 200 caracteres.")
    private String endereco;

    @Size(max = 80, message = "O bairro deve ter no máximo 80 caracteres.")
    private String bairro;

    private boolean ativo;
}
