package com.fatecferraz.sistemagas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fatecferraz.sistemagas.entity.PedidoEntity;
import com.fatecferraz.sistemagas.service.PedidoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoPaginaController {

    private final PedidoService pedidoService;

    public PedidoPaginaController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.buscar());
        return "pedidos";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("pedido", new PedidoEntity());
        model.addAttribute("editar", false);
        return "pedido-form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("pedido") PedidoEntity pedido,
                         Model model,
                         RedirectAttributes redirect) {
        String erro = validarCampos(pedido);
        if (erro != null) {
            model.addAttribute("erro", erro);
            model.addAttribute("editar", false);
            return "pedido-form";
        }
        try {
            pedidoService.salvar(pedido);
            redirect.addFlashAttribute("mensagem", "Pedido cadastrado com sucesso!");
            return "redirect:/pedidos";
        } catch (RuntimeException ex) {
            model.addAttribute("erro", "Não foi possível cadastrar o pedido.");
            model.addAttribute("editar", false);
            return "pedido-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        try {
            PedidoEntity pedido = pedidoService.buscarPorId(id);
            if (pedido == null) {
                redirect.addFlashAttribute("erro", "Pedido não encontrado.");
                return "redirect:/pedidos";
            }
            model.addAttribute("pedido", pedido);
            model.addAttribute("editar", true);
            return "pedido-form";
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Pedido não encontrado.");
            return "redirect:/pedidos";
        }
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Integer id,
                            @ModelAttribute("pedido") PedidoEntity pedido,
                            Model model,
                            RedirectAttributes redirect) {
        String erro = validarCampos(pedido);
        if (erro != null) {
            pedido.setIdPedido(id);
            model.addAttribute("erro", erro);
            model.addAttribute("editar", true);
            return "pedido-form";
        }
        try {
            PedidoEntity atualizado = pedidoService.atualizar(id, pedido);
            if (atualizado == null) {
                redirect.addFlashAttribute("erro", "Pedido não encontrado.");
            } else {
                redirect.addFlashAttribute("mensagem", "Pedido atualizado com sucesso!");
            }
            return "redirect:/pedidos";
        } catch (RuntimeException ex) {
            pedido.setIdPedido(id);
            model.addAttribute("erro", "Não foi possível atualizar o pedido.");
            model.addAttribute("editar", true);
            return "pedido-form";
        }
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            pedidoService.excluir(id);
            redirect.addFlashAttribute("mensagem", "Operação de exclusão concluída.");
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Não foi possível excluir o pedido informado.");
        }
        return "redirect:/pedidos";
    }

    private String validarCampos(PedidoEntity pedido) {
        if (pedido.getIdCliente() == null) {
            return "Informe o ID do usuário/cliente.";
        }
        if (pedido.getIdBotijao() == null) {
            return "Informe o ID do botijão.";
        }
        return null;
    }
}