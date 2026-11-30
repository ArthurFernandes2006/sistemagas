package com.fatecferraz.sistemagas.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fatecferraz.sistemagas.entity.BotijaoEntity;
import com.fatecferraz.sistemagas.repository.BotijaoRepository;

@Service
public class BotijaoService {

    private final BotijaoRepository repository;

    public BotijaoService(BotijaoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<BotijaoEntity> buscar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public BotijaoEntity buscarPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Botijão não encontrado: " + id));
    }

    @Transactional
    public BotijaoEntity salvar(BotijaoEntity botijao) {
        botijao.setIdBotijao(null);
        return repository.save(botijao);
    }

    @Transactional
    public BotijaoEntity atualizar(Integer id, BotijaoEntity novosDados) {
        BotijaoEntity atual = buscarPorId(id);
        atual.setTipoBotijao(novosDados.getTipoBotijao());
        atual.setPesoBotijao(novosDados.getPesoBotijao());
        atual.setValorUnitario(novosDados.getValorUnitario());
        atual.setQuantidadeEstoque(novosDados.getQuantidadeEstoque());
        return repository.save(atual);
    }

    @Transactional
    public void excluir(Integer id) {
        BotijaoEntity botijao = buscarPorId(id);
        repository.delete(botijao);
    }
}