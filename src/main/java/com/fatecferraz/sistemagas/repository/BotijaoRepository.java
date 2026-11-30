package com.fatecferraz.sistemagas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatecferraz.sistemagas.entity.BotijaoEntity;

public interface BotijaoRepository
    extends JpaRepository<BotijaoEntity,Integer>{    
}