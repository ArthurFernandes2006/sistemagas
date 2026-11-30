package com.fatecferraz.sistemagas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatecferraz.sistemagas.entity.ClienteEntity;

public interface ClienteRepository
    extends JpaRepository<ClienteEntity,Integer>{

}
