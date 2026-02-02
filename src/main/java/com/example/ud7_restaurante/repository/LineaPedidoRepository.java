package com.example.ud7_restaurante.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ud7_restaurante.model.LineaPedido;

@Repository
public interface LineaPedidoRepository extends JpaRepository<LineaPedido, Long>{
    public List<LineaPedido> findByPedidoId(Long idPedido);
}
