package com.fatecferraz.sistemagas.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fatecferraz.sistemagas.entity.PedidoEntity;
import com.fatecferraz.sistemagas.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<PedidoEntity> buscar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public PedidoEntity buscarPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado: " + id));
    }

    @Transactional
    public PedidoEntity salvar(PedidoEntity pedido) {
        pedido.setIdPedido(null);
        if (pedido.getDataPedido() == null) {
            pedido.setDataPedido(LocalDate.now());
        }
        return repository.save(pedido);
    }

    @Transactional
    public PedidoEntity atualizar(Integer id, PedidoEntity novosDados) {
        PedidoEntity atual = buscarPorId(id);
        atual.setIdCliente(novosDados.getIdCliente());
        atual.setIdBotijao(novosDados.getIdBotijao());
        if (novosDados.getDataPedido() != null) {
            atual.setDataPedido(novosDados.getDataPedido());
        }
        atual.setStatusPedido(novosDados.isStatusPedido());
        return repository.save(atual);
    }

    @Transactional
    public void excluir(Integer id) {
        PedidoEntity pedido = buscarPorId(id);
        repository.delete(pedido);
    }
}