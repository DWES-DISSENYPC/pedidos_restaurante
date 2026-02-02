package com.example.ud7_restaurante.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ud7_restaurante.model.Categoria;
import com.example.ud7_restaurante.model.Producto;
import java.util.List;


@Repository
public interface ProductoRepository  extends JpaRepository<Producto , Long>{

    public List<Producto> findByCategoria(Categoria categoria);

    public Boolean existsByNombre(String nombre);

}
