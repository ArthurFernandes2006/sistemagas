package com.fatecferraz.sistemagas.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import jakarta.validation.Validation;
import jakarta.validation.Validator;

import org.junit.jupiter.api.Test;

/** Confirma que o Lombok gera os acessores e que as anotações de validação funcionam. */
class EntitiesLombokValidationTest {

    private static final Validator VALIDATOR =
            Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void clienteDeveTerAcessoresLombokEValidarCampos() {
        ClienteEntity cliente = new ClienteEntity();
        cliente.setNomeCliente("Ana Souza");
        cliente.setTelefone("(11) 98800-1001");
        cliente.setEndereco("Rua das Flores, 120");
        cliente.setBairro("Centro");
        cliente.setAtivo(true);

        assertEquals("Ana Souza", cliente.getNomeCliente());
        assertEquals("Centro", cliente.getBairro());
        assertTrue(cliente.isAtivo());
        assertTrue(VALIDATOR.validate(cliente).isEmpty());

        cliente.setNomeCliente(" ");
        cliente.setTelefone("");
        cliente.setEndereco("");
        assertFalse(VALIDATOR.validate(cliente).isEmpty());
    }

    @Test
    void botijaoDeveTerAcessoresLombokEValidarCampos() {
        BotijaoEntity botijao = new BotijaoEntity(null, "P13", 13.0, 65.0, 10);

        assertEquals("P13", botijao.getTipoBotijao());
        assertEquals(13.0, botijao.getPesoBotijao());
        assertEquals(65.0, botijao.getValorUnitario());
        assertEquals(10, botijao.getQuantidadeEstoque());
        assertTrue(VALIDATOR.validate(botijao).isEmpty());

        botijao.setTipoBotijao("");
        botijao.setPesoBotijao(0);
        botijao.setValorUnitario(-1);
        botijao.setQuantidadeEstoque(-1);
        assertFalse(VALIDATOR.validate(botijao).isEmpty());
    }

    @Test
    void pedidoDeveTerAcessoresLombokEValidarChaves() {
        PedidoEntity pedido = new PedidoEntity();
        pedido.setIdCliente(1);
        pedido.setIdBotijao(2);
        pedido.setDataPedido(LocalDate.of(2026, 11, 30));
        pedido.setStatusPedido(false);

        assertEquals(1, pedido.getIdCliente());
        assertEquals(2, pedido.getIdBotijao());
        assertEquals(LocalDate.of(2026, 11, 30), pedido.getDataPedido());
        assertFalse(pedido.isStatusPedido());
        assertTrue(VALIDATOR.validate(pedido).isEmpty());

        pedido.setIdCliente(null);
        pedido.setIdBotijao(null);
        assertFalse(VALIDATOR.validate(pedido).isEmpty());
    }
}
