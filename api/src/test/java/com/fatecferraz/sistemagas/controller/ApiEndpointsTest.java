package com.fatecferraz.sistemagas.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Smoke test dos endpoints REST e das páginas Thymeleaf preservadas. */
@SpringBootTest
@AutoConfigureMockMvc
class ApiEndpointsTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveListarRecursosNasTresApis() throws Exception {
        mockMvc.perform(get("/api/clientes")).andExpect(status().isOk());
        mockMvc.perform(get("/api/botijoes")).andExpect(status().isOk());
        mockMvc.perform(get("/api/pedidos")).andExpect(status().isOk());
    }

    @Test
    void deveManterPaginasThymeleafNaPorta8080() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
        mockMvc.perform(get("/clientes")).andExpect(status().isOk());
        mockMvc.perform(get("/botijoes")).andExpect(status().isOk());
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk());
    }

    @Test
    void deveRejeitarClienteInvalidoComValidacaoLombokBeanValidation() throws Exception {
        String jsonInvalido = """
                {
                  "nomeCliente": "",
                  "telefone": "",
                  "endereco": "",
                  "ativo": true
                }
                """;

        mockMvc.perform(post("/api/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonInvalido))
                .andExpect(status().isBadRequest());
    }
}
