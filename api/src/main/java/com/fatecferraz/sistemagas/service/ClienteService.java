package com.fatecferraz.sistemagas.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fatecferraz.sistemagas.entity.ClienteEntity;
import com.fatecferraz.sistemagas.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ClienteEntity> buscar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public ClienteEntity buscarPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado: " + id));
    }

    @Transactional
    public ClienteEntity salvar(ClienteEntity cliente) {
        cliente.setIdCliente(null);
        return repository.save(cliente);
    }

    @Transactional
    public ClienteEntity atualizar(Integer id, ClienteEntity novosDados) {
        ClienteEntity atual = buscarPorId(id);
        atual.setNomeCliente(novosDados.getNomeCliente());
        atual.setTelefone(novosDados.getTelefone());
        atual.setEndereco(novosDados.getEndereco());
        atual.setBairro(novosDados.getBairro());
        atual.setAtivo(novosDados.isAtivo());
        return repository.save(atual);
    }

    @Transactional
    public void excluir(Integer id) {
        ClienteEntity cliente = buscarPorId(id);
        repository.delete(cliente);
    }
}