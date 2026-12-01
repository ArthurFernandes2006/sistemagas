package com.fatecferraz.sistemagas.controller;

import com.fatecferraz.sistemagas.entity.ClienteEntity;
import com.fatecferraz.sistemagas.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClientePaginaController {

    private final ClienteService clienteService;

    public ClientePaginaController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.buscar());
        return "clientes";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("cliente", new ClienteEntity());
        model.addAttribute("editar", false);
        return "cliente-form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("cliente") ClienteEntity cliente,
                         Model model,
                         RedirectAttributes redirect) {
        String erro = validarCampos(cliente);
        if (erro != null) {
            model.addAttribute("erro", erro);
            model.addAttribute("editar", false);
            return "cliente-form";
        }
        try {
            clienteService.salvar(cliente);
            redirect.addFlashAttribute("mensagem", "Cliente cadastrado com sucesso!");
            return "redirect:/clientes";
        } catch (RuntimeException ex) {
            model.addAttribute("erro", "Não foi possível cadastrar o cliente.");
            model.addAttribute("editar", false);
            return "cliente-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        try {
            ClienteEntity cliente = clienteService.buscarPorId(id);
            if (cliente == null) {
                redirect.addFlashAttribute("erro", "Cliente não encontrado.");
                return "redirect:/clientes";
            }
            model.addAttribute("cliente", cliente);
            model.addAttribute("editar", true);
            return "cliente-form";
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Cliente não encontrado.");
            return "redirect:/clientes";
        }
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Integer id,
                            @ModelAttribute("cliente") ClienteEntity cliente,
                            Model model,
                            RedirectAttributes redirect) {
        String erro = validarCampos(cliente);
        if (erro != null) {
            cliente.setIdCliente(id);
            model.addAttribute("erro", erro);
            model.addAttribute("editar", true);
            return "cliente-form";
        }
        try {
            ClienteEntity atualizado = clienteService.atualizar(id, cliente);
            if (atualizado == null) {
                redirect.addFlashAttribute("erro", "Cliente não encontrado.");
            } else {
                redirect.addFlashAttribute("mensagem", "Cliente atualizado com sucesso!");
            }
            return "redirect:/clientes";
        } catch (RuntimeException ex) {
            cliente.setIdCliente(id);
            model.addAttribute("erro", "Não foi possível atualizar o cliente.");
            model.addAttribute("editar", true);
            return "cliente-form";
        }
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            clienteService.excluir(id);
            redirect.addFlashAttribute("mensagem", "Operação de exclusão concluída.");
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Não foi possível excluir o cliente informado.");
        }
        return "redirect:/clientes";
    }

    private String validarCampos(ClienteEntity cliente) {
        if (cliente.getNomeCliente() == null || cliente.getNomeCliente().isBlank()) {
            return "Informe o nome do cliente.";
        }
        if (cliente.getTelefone() == null || cliente.getTelefone().isBlank()) {
            return "Informe o telefone do cliente.";
        }
        if (cliente.getEndereco() == null || cliente.getEndereco().isBlank()) {
            return "Informe o endereço do cliente.";
        }
        return null;
    }
}