package com.example.ud7_restaurante.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ud7_restaurante.model.Mesa;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long>{

}
