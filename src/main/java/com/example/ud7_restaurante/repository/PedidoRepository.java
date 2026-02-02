package com.example.ud7_restaurante.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ud7_restaurante.model.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long>{
    public List<Pedido> findByTotalLessThan(Double precio);
}
