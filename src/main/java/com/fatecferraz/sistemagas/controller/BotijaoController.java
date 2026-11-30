package com.fatecferraz.sistemagas.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatecferraz.sistemagas.entity.BotijaoEntity;
import com.fatecferraz.sistemagas.service.BotijaoService;

@RestController
@RequestMapping("/api/botijoes")
public class BotijaoController {

    private final BotijaoService service;

    public BotijaoController(BotijaoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<BotijaoEntity>> buscar() {
        return ResponseEntity.ok(service.buscar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BotijaoEntity> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<BotijaoEntity> salvar(@RequestBody @Valid BotijaoEntity botijao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(botijao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BotijaoEntity> atualizar(@PathVariable Integer id, @RequestBody @Valid BotijaoEntity botijao) {
        return ResponseEntity.ok(service.atualizar(id, botijao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}