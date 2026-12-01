package com.fatecferraz.sistemagas.controller;

import com.fatecferraz.sistemagas.entity.BotijaoEntity;
import com.fatecferraz.sistemagas.service.BotijaoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/botijoes")
public class BotijaoPaginaController {

    private final BotijaoService botijaoService;

    public BotijaoPaginaController(BotijaoService botijaoService) {
        this.botijaoService = botijaoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("botijoes", botijaoService.buscar());
        return "botijoes";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("botijao", new BotijaoEntity());
        model.addAttribute("editar", false);
        return "botijao-form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("botijao") BotijaoEntity botijao,
                         Model model,
                         RedirectAttributes redirect) {
        String erro = validarCampos(botijao);
        if (erro != null) {
            model.addAttribute("erro", erro);
            model.addAttribute("editar", false);
            return "botijao-form";
        }
        try {
            botijaoService.salvar(botijao);
            redirect.addFlashAttribute("mensagem", "Botijão cadastrado com sucesso!");
            return "redirect:/botijoes";
        } catch (RuntimeException ex) {
            model.addAttribute("erro", "Não foi possível cadastrar o botijão.");
            model.addAttribute("editar", false);
            return "botijao-form";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes redirect) {
        try {
            BotijaoEntity botijao = botijaoService.buscarPorId(id);
            if (botijao == null) {
                redirect.addFlashAttribute("erro", "Botijão não encontrado.");
                return "redirect:/botijoes";
            }
            model.addAttribute("botijao", botijao);
            model.addAttribute("editar", true);
            return "botijao-form";
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Botijão não encontrado.");
            return "redirect:/botijoes";
        }
    }

    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Integer id,
                            @ModelAttribute("botijao") BotijaoEntity botijao,
                            Model model,
                            RedirectAttributes redirect) {
        String erro = validarCampos(botijao);
        if (erro != null) {
            botijao.setIdBotijao(id);
            model.addAttribute("erro", erro);
            model.addAttribute("editar", true);
            return "botijao-form";
        }
        try {
            BotijaoEntity atualizado = botijaoService.atualizar(id, botijao);
            if (atualizado == null) {
                redirect.addFlashAttribute("erro", "Botijão não encontrado.");
            } else {
                redirect.addFlashAttribute("mensagem", "Botijão atualizado com sucesso!");
            }
            return "redirect:/botijoes";
        } catch (RuntimeException ex) {
            botijao.setIdBotijao(id);
            model.addAttribute("erro", "Não foi possível atualizar o botijão.");
            model.addAttribute("editar", true);
            return "botijao-form";
        }
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            botijaoService.excluir(id);
            redirect.addFlashAttribute("mensagem", "Operação de exclusão concluída.");
        } catch (RuntimeException ex) {
            redirect.addFlashAttribute("erro", "Não foi possível excluir o botijão informado.");
        }
        return "redirect:/botijoes";
    }

    private String validarCampos(BotijaoEntity botijao) {
        if (botijao.getTipoBotijao() == null || botijao.getTipoBotijao().isBlank()) {
            return "Informe o tipo do botijão.";
        }
        if (botijao.getPesoBotijao() <= 0) {
            return "Informe um peso válido para o botijão.";
        }
        if (botijao.getValorUnitario() <= 0) {
            return "Informe um valor unitário válido.";
        }
        if (botijao.getQuantidadeEstoque() < 0) {
            return "A quantidade em estoque não pode ser negativa.";
        }
        return null;
    }
}