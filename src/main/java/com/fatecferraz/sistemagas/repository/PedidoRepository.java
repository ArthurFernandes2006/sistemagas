package com.fatecferraz.sistemagas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatecferraz.sistemagas.entity.PedidoEntity;

public interface PedidoRepository
    extends JpaRepository<PedidoEntity,Integer>{

}
